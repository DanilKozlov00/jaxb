package com.ecarx.config_plugin.utils.base;

import android.util.Base64;
import com.ecarx.framework.AppPlugins;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class EncryptUtils {
    private static final int e = 117;
    private static final String f = "DES";
    private static final String g = "DESede";
    private static final String h = "AES";
    private static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
    public static String a = "DES/ECB/NoPadding";
    public static String b = "DESede/ECB/NoPadding";
    public static String c = "AES/ECB/NoPadding";
    private static final char[] i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String a(int i2) {
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        int length = d.length;
        for (int i3 = 0; i3 < i2; i3++) {
            stringBuffer.append(d[random.nextInt(length)]);
        }
        return stringBuffer.toString();
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, g);
        Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        cipher.init(1, secretKeySpec);
        return cipher.doFinal(bArr2);
    }

    public static byte[] a(byte[] bArr, String str) throws Exception {
        byte[] bArrDoFinal;
        PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str, 0)));
        Cipher cipher = Cipher.getInstance("RSA/None/PKCS1Padding");
        cipher.init(1, privateKeyGeneratePrivate);
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 0;
        int i3 = 0;
        while (length - i3 > 0) {
            if (length - i3 > 117) {
                bArrDoFinal = cipher.doFinal(bArr, i3, 117);
            } else {
                bArrDoFinal = cipher.doFinal(bArr, i3, length - i3);
            }
            byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
            int i4 = i2 + 1;
            i3 = i4 * 117;
            i2 = i4;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray;
    }

    public static byte[] b(byte[] bArr, String str) throws Exception {
        PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str, 0)));
        Signature signature = Signature.getInstance("MD5withRSA");
        signature.initSign(privateKeyGeneratePrivate);
        signature.update(bArr);
        return signature.sign();
    }

    public static boolean a(byte[] bArr, String str, byte[] bArr2) throws Exception {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
        Signature signature = Signature.getInstance("MD5withRSA");
        signature.initVerify(publicKeyGeneratePublic);
        signature.update(bArr);
        return signature.verify(bArr2);
    }

    public static String a(String str) {
        return a(str.getBytes());
    }

    public static String a(byte[] bArr) {
        return o(b(bArr));
    }

    public static byte[] b(byte[] bArr) {
        return c(bArr, "MD2");
    }

    public static String b(String str) {
        return c(str.getBytes());
    }

    public static String a(String str, String str2) {
        return o(d((str + str2).getBytes()));
    }

    public static String c(byte[] bArr) {
        return o(d(bArr));
    }

    public static String b(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return o(d(bArr3));
    }

    public static byte[] d(byte[] bArr) {
        return c(bArr, "MD5");
    }

    public static String c(String str) {
        return a(k(str) ? null : new File(str));
    }

    public static byte[] d(String str) {
        return b(k(str) ? null : new File(str));
    }

    public static String a(File file) {
        return o(b(file));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] b(java.io.File r5) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r5 != 0) goto L4
        L3:
            return r0
        L4:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.security.NoSuchAlgorithmException -> L2f java.lang.Throwable -> L42 java.io.IOException -> L51
            r2.<init>(r5)     // Catch: java.security.NoSuchAlgorithmException -> L2f java.lang.Throwable -> L42 java.io.IOException -> L51
            java.lang.String r1 = "MD5"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch: java.lang.Throwable -> L4c java.security.NoSuchAlgorithmException -> L4f java.io.IOException -> L54
            java.security.DigestInputStream r3 = new java.security.DigestInputStream     // Catch: java.lang.Throwable -> L4c java.security.NoSuchAlgorithmException -> L4f java.io.IOException -> L54
            r3.<init>(r2, r1)     // Catch: java.lang.Throwable -> L4c java.security.NoSuchAlgorithmException -> L4f java.io.IOException -> L54
            r1 = 262144(0x40000, float:3.67342E-40)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L4c java.security.NoSuchAlgorithmException -> L4f java.io.IOException -> L54
        L19:
            int r4 = r3.read(r1)     // Catch: java.lang.Throwable -> L4c java.security.NoSuchAlgorithmException -> L4f java.io.IOException -> L54
            if (r4 > 0) goto L19
            java.security.MessageDigest r1 = r3.getMessageDigest()     // Catch: java.lang.Throwable -> L4c java.security.NoSuchAlgorithmException -> L4f java.io.IOException -> L54
            byte[] r0 = r1.digest()     // Catch: java.lang.Throwable -> L4c java.security.NoSuchAlgorithmException -> L4f java.io.IOException -> L54
            if (r2 == 0) goto L3
            r2.close()     // Catch: java.io.IOException -> L2d
            goto L3
        L2d:
            r1 = move-exception
            goto L3
        L2f:
            r1 = move-exception
            r2 = r0
        L31:
            java.lang.Class<com.ecarx.config_plugin.utils.base.EncryptUtils> r3 = com.ecarx.config_plugin.utils.base.EncryptUtils.class
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Throwable -> L4c
            com.ecarx.framework.AppPlugins.a(r3, r1)     // Catch: java.lang.Throwable -> L4c
            if (r2 == 0) goto L3
            r2.close()     // Catch: java.io.IOException -> L40
            goto L3
        L40:
            r1 = move-exception
            goto L3
        L42:
            r1 = move-exception
            r2 = r0
        L44:
            if (r2 == 0) goto L49
            r2.close()     // Catch: java.io.IOException -> L4a
        L49:
            throw r1
        L4a:
            r0 = move-exception
            goto L49
        L4c:
            r0 = move-exception
            r1 = r0
            goto L44
        L4f:
            r1 = move-exception
            goto L31
        L51:
            r1 = move-exception
            r2 = r0
            goto L31
        L54:
            r1 = move-exception
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ecarx.config_plugin.utils.base.EncryptUtils.b(java.io.File):byte[]");
    }

    public static String e(String str) {
        return e(str.getBytes());
    }

    public static String e(byte[] bArr) {
        return o(f(bArr));
    }

    public static byte[] f(byte[] bArr) {
        return c(bArr, "SHA1");
    }

    public static String f(String str) {
        return g(str.getBytes());
    }

    public static String g(byte[] bArr) {
        return o(h(bArr));
    }

    public static byte[] h(byte[] bArr) {
        return c(bArr, "SHA224");
    }

    public static String g(String str) {
        return i(str.getBytes());
    }

    public static String i(byte[] bArr) {
        return o(j(bArr));
    }

    public static byte[] j(byte[] bArr) {
        return c(bArr, "SHA256");
    }

    public static String h(String str) {
        return k(str.getBytes());
    }

    public static String k(byte[] bArr) {
        return o(l(bArr));
    }

    public static byte[] l(byte[] bArr) {
        return c(bArr, "SHA384");
    }

    public static String i(String str) {
        return m(str.getBytes());
    }

    public static String m(byte[] bArr) {
        return o(n(bArr));
    }

    public static byte[] n(byte[] bArr) {
        return c(bArr, "SHA512");
    }

    private static byte[] c(byte[] bArr, String str) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e2) {
            AppPlugins.a(EncryptUtils.class.getName(), e2);
            return null;
        }
    }

    public static String b(String str, String str2) {
        return c(str.getBytes(), str2.getBytes());
    }

    public static String c(byte[] bArr, byte[] bArr2) {
        return o(d(bArr, bArr2));
    }

    public static byte[] d(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, "HmacMD5");
    }

    public static String c(String str, String str2) {
        return e(str.getBytes(), str2.getBytes());
    }

    public static String e(byte[] bArr, byte[] bArr2) {
        return o(f(bArr, bArr2));
    }

    public static byte[] f(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, "HmacSHA1");
    }

    public static String d(String str, String str2) {
        return g(str.getBytes(), str2.getBytes());
    }

    public static String g(byte[] bArr, byte[] bArr2) {
        return o(h(bArr, bArr2));
    }

    public static byte[] h(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, "HmacSHA224");
    }

    public static String e(String str, String str2) {
        return i(str.getBytes(), str2.getBytes());
    }

    public static String i(byte[] bArr, byte[] bArr2) {
        return o(j(bArr, bArr2));
    }

    public static byte[] j(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, "HmacSHA256");
    }

    public static String f(String str, String str2) {
        return k(str.getBytes(), str2.getBytes());
    }

    public static String k(byte[] bArr, byte[] bArr2) {
        return o(l(bArr, bArr2));
    }

    public static byte[] l(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, "HmacSHA384");
    }

    public static String g(String str, String str2) {
        return m(str.getBytes(), str2.getBytes());
    }

    public static String m(byte[] bArr, byte[] bArr2) {
        return o(n(bArr, bArr2));
    }

    public static byte[] n(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, "HmacSHA512");
    }

    private static byte[] a(byte[] bArr, byte[] bArr2, String str) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0) {
            return null;
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, str);
            Mac mac = Mac.getInstance(str);
            mac.init(secretKeySpec);
            return mac.doFinal(bArr);
        } catch (InvalidKeyException | NoSuchAlgorithmException e2) {
            AppPlugins.a(EncryptUtils.class.getName(), e2);
            return null;
        }
    }

    public static byte[] o(byte[] bArr, byte[] bArr2) {
        return p(q(bArr, bArr2));
    }

    public static String p(byte[] bArr, byte[] bArr2) {
        return o(q(bArr, bArr2));
    }

    public static byte[] q(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, f, a, true);
    }

    public static byte[] r(byte[] bArr, byte[] bArr2) {
        return s(q(bArr), bArr2);
    }

    public static byte[] a(String str, byte[] bArr) {
        return s(j(str), bArr);
    }

    public static byte[] s(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, f, a, false);
    }

    public static byte[] t(byte[] bArr, byte[] bArr2) {
        return p(v(bArr, bArr2));
    }

    public static String u(byte[] bArr, byte[] bArr2) {
        return o(v(bArr, bArr2));
    }

    public static byte[] v(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, g, b, true);
    }

    public static byte[] w(byte[] bArr, byte[] bArr2) {
        return x(q(bArr), bArr2);
    }

    public static byte[] b(String str, byte[] bArr) {
        return x(j(str), bArr);
    }

    public static byte[] x(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, g, b, false);
    }

    public static byte[] y(byte[] bArr, byte[] bArr2) {
        return p(A(bArr, bArr2));
    }

    public static String z(byte[] bArr, byte[] bArr2) {
        return o(A(bArr, bArr2));
    }

    public static byte[] A(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, h, c, true);
    }

    public static byte[] B(byte[] bArr, byte[] bArr2) {
        return C(q(bArr), bArr2);
    }

    public static byte[] c(String str, byte[] bArr) {
        return C(j(str), bArr);
    }

    public static byte[] C(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, h, c, false);
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, String str, String str2, boolean z) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0) {
            return null;
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, str);
            Cipher cipher = Cipher.getInstance(str2);
            cipher.init(z ? 1 : 2, secretKeySpec, new SecureRandom());
            return cipher.doFinal(bArr);
        } catch (Throwable th) {
            AppPlugins.a(EncryptUtils.class.getName(), th);
            return null;
        }
    }

    private static String o(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return null;
        }
        char[] cArr = new char[length << 1];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i2 + 1;
            cArr[i2] = i[(bArr[i3] >>> 4) & 15];
            i2 = i4 + 1;
            cArr[i4] = i[bArr[i3] & 15];
        }
        return new String(cArr);
    }

    private static byte[] j(String str) {
        if (k(str)) {
            return null;
        }
        int length = str.length();
        if (length % 2 != 0) {
            str = "0" + str;
            length++;
        }
        char[] charArray = str.toUpperCase().toCharArray();
        byte[] bArr = new byte[length >> 1];
        for (int i2 = 0; i2 < length; i2 += 2) {
            bArr[i2 >> 1] = (byte) ((a(charArray[i2]) << 4) | a(charArray[i2 + 1]));
        }
        return bArr;
    }

    private static int a(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        if (c2 >= 'A' && c2 <= 'F') {
            return (c2 - 'A') + 10;
        }
        throw new IllegalArgumentException();
    }

    private static byte[] p(byte[] bArr) {
        return Base64.encode(bArr, 2);
    }

    private static byte[] q(byte[] bArr) {
        return Base64.decode(bArr, 2);
    }

    private static boolean k(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!Character.isWhitespace(str.charAt(i2))) {
                return false;
            }
        }
        return true;
    }
}
