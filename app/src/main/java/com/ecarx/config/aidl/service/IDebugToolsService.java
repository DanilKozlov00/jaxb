package com.ecarx.config.aidl.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.ecarx.config.aidl.model.EcarxIdInfo;
import com.ecarx.config.aidl.model.MachineInfoKey;
import com.ecarx.config.aidl.model.TspEnvType;
import com.ecarx.config.aidl.service.IReportMachineInfoCallback;
import com.ecarx.config.aidl.service.IUploadLogCallback;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface IDebugToolsService extends IInterface {
    String a() throws RemoteException;

    void a(EcarxIdInfo ecarxIdInfo) throws RemoteException;

    void a(IReportMachineInfoCallback iReportMachineInfoCallback) throws RemoteException;

    void a(String str, String str2, IUploadLogCallback iUploadLogCallback) throws RemoteException;

    boolean a(MachineInfoKey machineInfoKey, String str) throws RemoteException;

    boolean a(TspEnvType tspEnvType) throws RemoteException;

    Map b() throws RemoteException;

    public static abstract class Stub extends Binder implements IDebugToolsService {
        static final int a = 1;
        static final int b = 2;
        static final int c = 3;
        static final int d = 4;
        static final int e = 5;
        static final int f = 6;
        static final int g = 7;
        private static final String h = "com.ecarx.config.aidl.service.IDebugToolsService";

        public Stub() {
            attachInterface(this, h);
        }

        public static IDebugToolsService a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(h);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IDebugToolsService)) {
                return (IDebugToolsService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface(h);
                    String strA = a();
                    parcel2.writeNoException();
                    parcel2.writeString(strA);
                    return true;
                case 2:
                    parcel.enforceInterface(h);
                    boolean zA = a(parcel.readInt() != 0 ? TspEnvType.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zA ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface(h);
                    Map mapB = b();
                    parcel2.writeNoException();
                    parcel2.writeMap(mapB);
                    return true;
                case 4:
                    parcel.enforceInterface(h);
                    boolean zA2 = a(parcel.readInt() != 0 ? MachineInfoKey.CREATOR.createFromParcel(parcel) : null, parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zA2 ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface(h);
                    a(IReportMachineInfoCallback.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(h);
                    a(parcel.readString(), parcel.readString(), IUploadLogCallback.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface(h);
                    a(parcel.readInt() != 0 ? EcarxIdInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 1598968902:
                    parcel2.writeString(h);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements IDebugToolsService {
            private IBinder a;

            Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public String c() {
                return Stub.h;
            }

            @Override // com.ecarx.config.aidl.service.IDebugToolsService
            public String a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.h);
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ecarx.config.aidl.service.IDebugToolsService
            public boolean a(TspEnvType tspEnvType) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.h);
                    if (tspEnvType != null) {
                        parcelObtain.writeInt(1);
                        tspEnvType.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ecarx.config.aidl.service.IDebugToolsService
            public Map b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.h);
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ecarx.config.aidl.service.IDebugToolsService
            public boolean a(MachineInfoKey machineInfoKey, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.h);
                    if (machineInfoKey != null) {
                        parcelObtain.writeInt(1);
                        machineInfoKey.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    this.a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ecarx.config.aidl.service.IDebugToolsService
            public void a(IReportMachineInfoCallback iReportMachineInfoCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.h);
                    parcelObtain.writeStrongBinder(iReportMachineInfoCallback != null ? iReportMachineInfoCallback.asBinder() : null);
                    this.a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ecarx.config.aidl.service.IDebugToolsService
            public void a(String str, String str2, IUploadLogCallback iUploadLogCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.h);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongBinder(iUploadLogCallback != null ? iUploadLogCallback.asBinder() : null);
                    this.a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ecarx.config.aidl.service.IDebugToolsService
            public void a(EcarxIdInfo ecarxIdInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.h);
                    if (ecarxIdInfo != null) {
                        parcelObtain.writeInt(1);
                        ecarxIdInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
