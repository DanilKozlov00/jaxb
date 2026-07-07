package com.geely.car.factory;

import android.app.Instrumentation;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.lge.car.base.LgeCarPropertyAgent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;
import lge.car.property.LgeCarPropertyValue;
import vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyVehicleProperty;

/* JADX INFO: loaded from: classes.dex */
public class UtilProcessor {
    private static final String TAG = "MPAT.Util";
    private static UtilProcessor utilProcessor;
    private boolean mbBootStatus = false;
    private boolean mbOemSwStatus = false;
    private int mLastDvrEventCount = 0;
    private int mFactoryResetFinishedStatus = 0;
    private Context mContext = null;
    private LgeCarPropertyAgent mPropertyAgent = null;

    private UtilProcessor() {
    }

    public static synchronized UtilProcessor getInstance() {
        if (utilProcessor == null) {
            utilProcessor = new UtilProcessor();
        }
        return utilProcessor;
    }

    public void initUtilProcessor(Context context, LgeCarPropertyAgent agent) {
        this.mContext = context;
        this.mPropertyAgent = agent;
        bootCheck();
        this.mbOemSwStatus = !getSWVersion().equals("");
    }

    public boolean getIsBootComplete() {
        return this.mbBootStatus;
    }

    private void bootCheck() {
        IntentFilter intentfilter = new IntentFilter();
        intentfilter.addAction("android.intent.action.BOOT_COMPLETED");
        intentfilter.setPriority(999);
        this.mContext.registerReceiver(new BroadcastReceiver() { // from class: com.geely.car.factory.UtilProcessor.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                UtilProcessor.this.mbBootStatus = true;
                Log.i(UtilProcessor.TAG, "bootStatus: " + String.valueOf(UtilProcessor.this.mbBootStatus));
            }
        }, intentfilter);
    }

    public boolean getIsOemSwImage() {
        return this.mbOemSwStatus;
    }

    public String getSWVersion() {
        String swVersion = "";
        try {
            File file = new File("/etc/version.txt");
            FileReader filereader = new FileReader(file);
            BufferedReader bufReader = new BufferedReader(filereader);
            swVersion = bufReader.readLine();
            bufReader.close();
            return swVersion;
        } catch (FileNotFoundException e) {
            Log.e(TAG, "FileNotFoundException");
            return swVersion;
        } catch (IOException e2) {
            Log.e(TAG, "IOException");
            return swVersion;
        }
    }

    public String getKernelVersion() {
        String kernelVersion = "";
        try {
            File file = new File(DefLib.KERNEL_VERSION_FILE);
            FileReader filereader = new FileReader(file);
            BufferedReader bufReader = new BufferedReader(filereader);
            String[] procVersionData = bufReader.readLine().split(" ");
            kernelVersion = procVersionData[2];
            bufReader.close();
            return kernelVersion;
        } catch (FileNotFoundException e) {
            Log.e(TAG, "FileNotFoundException");
            return kernelVersion;
        } catch (IOException e2) {
            Log.e(TAG, "IOException");
            return kernelVersion;
        }
    }

    public String getGpsVersion() {
        return getPackageVersion(DefLib.NAVI_PACKAGE_NAME);
    }

    public String getVrVersion() {
        return getPackageVersion("com.ecarx.xiaoka");
    }

    public String getTTSVersion() {
        return getPackageVersion("com.ecarx.xiaoka");
    }

    public String getPackageVersion(String packageName) {
        List<PackageInfo> packages = this.mContext.getPackageManager().getInstalledPackages(128);
        for (PackageInfo packageInfo : packages) {
            String packName = packageInfo.packageName;
            if (packName.equals(packageName)) {
                return trimNonValidCharacter(packageInfo.versionName);
            }
        }
        return new String("");
    }

    public String trimNonValidCharacter(String str) {
        StringBuilder ret = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isDigit(c) || Character.isLetter(c) || c == '.' || c == '-' || c == '_') {
                ret.append(c);
            }
        }
        return ret.toString();
    }

    public String getWpcSwVersion() {
        if (this.mPropertyAgent == null) {
            return DefLib.FM_RADIO_MODE;
        }
        LgeCarPropertyValue prop = this.mPropertyAgent.getProperty(GeelyVehicleProperty.WPC_STATE, 0);
        int wpcState = ((Integer) prop.getValue()).intValue();
        if (wpcState == 0) {
            return DefLib.FM_RADIO_MODE;
        }
        return DefLib.AM_RADIO_MODE;
    }

    public String getTemSwVersion(String arg) {
        String temVersion = DefLib.FM_RADIO_MODE;
        ArrayList<String> strArrayList = getProcCmdExecStdOut("/system/bin/ifconfig");
        for (String line : strArrayList) {
            int matchedIndex = line.indexOf("inet addr");
            if (matchedIndex >= 0) {
                String[] tokens = line.split(" ");
                for (String token : tokens) {
                    int matchedIndex2 = token.indexOf("addr");
                    if (matchedIndex2 >= 0) {
                        token.substring(5, token.length());
                    }
                }
            }
            if (line.contains(DefLib.TEM_INTERFACE_NAME)) {
                temVersion = DefLib.AM_RADIO_MODE;
            }
        }
        if (!arg.equals("")) {
            getProcCmdExecStdOut(arg);
        }
        return temVersion;
    }

    public boolean playUSBMusicFile() {
        final File mediaFile = getUsbRandomMusicFile();
        if (mediaFile == null) {
            Log.e(TAG, "playUSBMusicFile() no music file");
            return false;
        }
        new Thread(new Runnable() { // from class: com.geely.car.factory.UtilProcessor.2
            @Override // java.lang.Runnable
            public void run() {
                Looper.prepare();
                new Handler().post(new Runnable() { // from class: com.geely.car.factory.UtilProcessor.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW");
                            String extension = MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(mediaFile).toString());
                            String mimetype = MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension);
                            intent.setDataAndType(Uri.fromFile(mediaFile), mimetype);
                            UtilProcessor.this.mContext.startActivity(intent);
                        } catch (Exception e) {
                            Log.e(UtilProcessor.TAG, "playUSBMusicFile() playing error");
                        }
                    }
                });
                Looper.loop();
            }
        }).start();
        return true;
    }

    public File getUsbRandomMusicFile() {
        ArrayList<String> mountPaths = getUsbPath();
        for (String path : mountPaths) {
            File signWaveFile = new File(path + "/" + DefLib.SIGN_WAVE_FILE);
            if (signWaveFile.exists()) {
                return new File(path + "/" + DefLib.SIGN_WAVE_FILE);
            }
        }
        return null;
    }

    public static ArrayList<String> getUsbPath() {
        BufferedReader bufReader;
        ArrayList<String> list;
        ArrayList<String> pathList = null;
        try {
            bufReader = new BufferedReader(new FileReader(DefLib.PROC_MOUNT_FILE));
            list = new ArrayList<>();
        } catch (FileNotFoundException e) {
            Log.e(TAG, "FileNotFoundException", e);
        } catch (IOException e2) {
            Log.e(TAG, "IOException", e2);
        }
        while (true) {
            String line = bufReader.readLine();
            if (line == null) {
                break;
            }
            if (line.contains(DefLib.USB_MEDIA_PATH) && !line.contains(DefLib.BLK_DEV_PATH)) {
                StringTokenizer tokens = new StringTokenizer(line, " ");
                String path = tokens.nextToken();
                list.add(path);
            }
            return pathList;
        }
        pathList = new ArrayList<>();
        if (!list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                if (!pathList.contains(list.get(i))) {
                    pathList.add(list.get(i));
                }
            }
        }
        bufReader.close();
        return pathList;
    }

    public boolean getIsQfuseComplete() {
        ArrayList<String> propStrArrayList = getProcCmdExecStdOut("/system/bin/getprop ro.boot.qfprom_state");
        String propStr = propStrArrayList.get(0);
        return propStr.equals(DefLib.PROP_QFUSING_COMPLETE);
    }

    public ArrayList<String> getProcCmdExecStdOut(String cmd) {
        Process proc;
        BufferedReader bufferReader;
        int lineCnt;
        ArrayList<String> stdOut = null;
        try {
            proc = Runtime.getRuntime().exec(cmd);
            proc.waitFor();
            InputStream inputStream = proc.getInputStream();
            bufferReader = new BufferedReader(new InputStreamReader(inputStream));
            lineCnt = 0;
            stdOut = new ArrayList<>();
        } catch (IOException e) {
            Log.e(TAG, "getProcCmdExecStdOut() IO error");
        } catch (InterruptedException e2) {
            Log.e(TAG, "getProcCmdExecStdOut() Interrupt error");
        } catch (Exception e3) {
            Log.e(TAG, "getProcCmdExecStdOut() proc error");
        }
        while (true) {
            String line = bufferReader.readLine();
            if (line == null) {
                break;
            }
            lineCnt++;
            stdOut.add(line);
            return stdOut;
        }
        if (lineCnt == 0) {
            InputStream errorStream = proc.getErrorStream();
            BufferedReader errorBufferedReader = new BufferedReader(new InputStreamReader(errorStream));
            Log.i(TAG, "getProcCmdExecStdOut error: " + errorBufferedReader.readLine());
        }
        return stdOut;
    }

    public boolean getProcCmdExecResult(String cmd) {
        int exitCode = 1;
        try {
            Process proc = Runtime.getRuntime().exec(cmd);
            proc.waitFor();
            exitCode = proc.exitValue();
        } catch (IOException e) {
            Log.e(TAG, "getProcCmdExecResult() IO error");
        } catch (InterruptedException e2) {
            Log.e(TAG, "getProcCmdExecResult() Interrupt error");
        } catch (Exception e3) {
            Log.e(TAG, "getProcCmdExecResult() proc error");
        }
        return exitCode == 0;
    }

    public void sendAndroidSystemResetIntent() {
        Intent intent = new Intent("android.intent.action.FACTORY_RESET");
        intent.setPackage("android");
        intent.addFlags(268435456);
        intent.putExtra("android.intent.extra.REASON", "MasterClearConfirm");
        intent.putExtra("android.intent.extra.WIPE_EXTERNAL_STORAGE", true);
        this.mContext.sendBroadcastAsUser(intent, Process.myUserHandle());
    }

    public void sendKeyEvent(final int keyCode) {
        Intent intent;
        if (!getIsOemSwImage()) {
            new Thread(new Runnable() { // from class: com.geely.car.factory.UtilProcessor.3
                @Override // java.lang.Runnable
                public void run() {
                    new Instrumentation().sendKeyDownUpSync(keyCode);
                }
            }).start();
            return;
        }
        if (keyCode == 5) {
            intent = new Intent(DefLib.ECARX_ACTION_ECARX_CALL);
            intent.putExtra(DefLib.ECARX_EXTRA_ECARX_KEY_EVENT_TYPE, DefLib.KEYCODE_R_CALL);
            intent.setFlags(268435456);
        } else {
            switch (keyCode) {
                case 166:
                    intent = new Intent(DefLib.ECARX_ACTION_ECARX_KEY_SEEK_INC);
                    intent.putExtra(DefLib.ECARX_EXTRA_ECARX_KEY_EVENT_TYPE, DefLib.KEYCODE_R_SEEK_NEXT);
                    intent.setFlags(268435456);
                    break;
                case 167:
                    intent = new Intent(DefLib.ECARX_ACTION_ECARX_KEY_SEEK_DEC);
                    intent.putExtra(DefLib.ECARX_EXTRA_ECARX_KEY_EVENT_TYPE, DefLib.KEYCODE_R_SEEK_REVIOUS);
                    intent.setFlags(268435456);
                    break;
                default:
                    Log.e(TAG, "sendKeyEvent(): unknown key event");
                    return;
            }
        }
        this.mContext.sendBroadcastAsUser(intent, Process.myUserHandle());
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0031, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean getIsDimConnectedByLog() {
        /*
            r10 = this;
            java.lang.String r0 = ""
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = "/data/logger/main.log"
            r1.add(r2)
            r2 = 0
            r3 = r2
        Le:
            r4 = 20
            if (r3 >= r4) goto L2d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "/data/logger/main.log."
            r4.append(r5)
            java.lang.String r5 = java.lang.Integer.toString(r3)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r1.add(r4)
            int r3 = r3 + 1
            goto Le
        L2d:
            java.util.Iterator r3 = r1.iterator()     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
        L31:
            boolean r4 = r3.hasNext()     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
            if (r4 == 0) goto L8d
            java.lang.Object r4 = r3.next()     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
            java.io.File r5 = new java.io.File     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
            r5.<init>(r4)     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
            boolean r6 = r5.exists()     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
            if (r6 == 0) goto L7b
            java.io.FileReader r6 = new java.io.FileReader     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
            r6.<init>(r5)     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
            java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
            r7.<init>(r6)     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
        L52:
            java.lang.String r8 = r7.readLine()     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
            r0 = r8
            if (r8 == 0) goto L7b
            java.lang.String r8 = "MQTT_BROKER"
            boolean r8 = r0.contains(r8)     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
            if (r8 == 0) goto L52
            java.lang.String r8 = "MPAT.Util"
            boolean r8 = r0.contains(r8)     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
            r9 = 1
            if (r8 == r9) goto L52
            java.lang.String r8 = "198.18.40.1"
            boolean r8 = r0.contains(r8)     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
            if (r8 == 0) goto L52
            java.lang.String r8 = "connected"
            boolean r8 = r0.contains(r8)     // Catch: java.io.IOException -> L7c java.io.FileNotFoundException -> L85
            if (r8 == 0) goto L52
            return r9
        L7b:
            goto L31
        L7c:
            r3 = move-exception
            java.lang.String r4 = "MPAT.Util"
            java.lang.String r5 = "IOException"
            android.util.Log.e(r4, r5)
            goto L8e
        L85:
            r3 = move-exception
            java.lang.String r4 = "MPAT.Util"
            java.lang.String r5 = "FileNotFoundException"
            android.util.Log.e(r4, r5)
        L8d:
        L8e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geely.car.factory.UtilProcessor.getIsDimConnectedByLog():boolean");
    }

    public boolean getIsDimConnectedByPing() {
        String strPacketLoss = "";
        ArrayList<String> strArrayList = getProcCmdExecStdOut("/system/bin/ping -c 1 198.18.40.1");
        Iterator<String> itr = strArrayList.iterator();
        while (true) {
            if (!itr.hasNext()) {
                return false;
            }
            String outputLine = itr.next();
            if (outputLine.contains("statistics")) {
                if (!itr.hasNext()) {
                    Log.e(TAG, "getIsDimConnectedByPing() no statistics information.");
                    return false;
                }
                String outputLine2 = itr.next();
                String[] tokens = outputLine2.split(" ");
                for (String token : tokens) {
                    if (token.contains("%")) {
                        strPacketLoss = token;
                    }
                }
                if (strPacketLoss.equals("0%")) {
                    return true;
                }
            }
        }
    }

    public boolean getIsDimConnectedByRegister() {
        String regVideo = "";
        String regVideo2 = "";
        try {
            File dimVidRegFile = new File(DefLib.DIM_VIDEO_REGISTER_FILE_PATH);
            if (dimVidRegFile.exists()) {
                FileReader filereader = new FileReader(dimVidRegFile);
                BufferedReader bufReader = new BufferedReader(filereader);
                while (true) {
                    String line = bufReader.readLine();
                    if (line == null) {
                        break;
                    }
                    regVideo = "";
                    regVideo2 = "";
                    if (line.contains("err")) {
                        String[] tokens = line.split(" ");
                        String regLink = regVideo2;
                        String regVideo3 = regVideo;
                        for (String token : tokens) {
                            try {
                                if (token.contains("video")) {
                                    regVideo3 = token.substring(6, token.length() - 2);
                                }
                                if (token.contains("link")) {
                                    regLink = token.substring(5, token.length() - 2);
                                }
                            } catch (FileNotFoundException e) {
                                Log.e(TAG, "FileNotFoundException");
                                return false;
                            } catch (IOException e2) {
                                Log.e(TAG, "IOException");
                                return false;
                            }
                        }
                        Log.v(TAG, "Video error: " + regVideo3 + ", Link error: " + regLink);
                        if (!regVideo3.equals(DefLib.FM_RADIO_MODE) || !regLink.equals(DefLib.FM_RADIO_MODE)) {
                            regVideo = regVideo3;
                            regVideo2 = regLink;
                        } else {
                            return true;
                        }
                    }
                }
            } else {
                Log.e(TAG, "getIsDimConnectedByRegister() failed to read file");
                return false;
            }
        } catch (FileNotFoundException e3) {
        } catch (IOException e4) {
        }
    }

    public boolean getIsDvrConnectedByLog() {
        int eventCount = -1;
        ArrayList<String> strArrayList = getProcCmdExecStdOut("logcat -d -s EvsDriver");
        for (String outputLine : strArrayList) {
            if (outputLine.contains("EventCount")) {
                String[] tokens = outputLine.split(" ");
                eventCount = Integer.parseInt(tokens[tokens.length - 1]);
            }
        }
        Log.d(TAG, "getIsDvrConnectedByLog() mLastDvrEventCount: " + Integer.toString(this.mLastDvrEventCount) + ", eventCount: " + Integer.toString(eventCount));
        if (eventCount != -1 && this.mLastDvrEventCount != eventCount) {
            this.mLastDvrEventCount = eventCount;
            return true;
        }
        return false;
    }

    public void setFactoryResetFinishStatus(int finished) {
        this.mFactoryResetFinishedStatus = finished;
    }

    public boolean getFactoryResetFinishStatus() {
        return this.mFactoryResetFinishedStatus == 3;
    }
}
