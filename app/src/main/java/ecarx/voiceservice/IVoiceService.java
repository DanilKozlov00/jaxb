package ecarx.voiceservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import ecarx.voiceservice.IChatObserver;
import ecarx.voiceservice.IMusicIntentObserver;
import ecarx.voiceservice.IRadioIntentObserver;
import ecarx.voiceservice.ISttObserver;
import ecarx.voiceservice.IVoiceObserver;
import ecarx.voiceservice.contact.ContactInfo;
import ecarx.voiceservice.role.SpeakerRole;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IVoiceService extends IInterface {
    boolean a() throws RemoteException;

    boolean a(int i) throws RemoteException;

    boolean a(int i, int i2, List<ContactInfo> list) throws RemoteException;

    boolean a(int i, IMusicIntentObserver iMusicIntentObserver) throws RemoteException;

    boolean a(int i, ISttObserver iSttObserver) throws RemoteException;

    boolean a(int i, String str) throws RemoteException;

    boolean a(int i, String str, IBinder iBinder) throws RemoteException;

    boolean a(IChatObserver iChatObserver) throws RemoteException;

    boolean a(IMusicIntentObserver iMusicIntentObserver) throws RemoteException;

    boolean a(IRadioIntentObserver iRadioIntentObserver) throws RemoteException;

    boolean a(IVoiceObserver iVoiceObserver) throws RemoteException;

    boolean a(String str) throws RemoteException;

    boolean a(String str, int i) throws RemoteException;

    boolean a(List<ContactInfo> list) throws RemoteException;

    void b() throws RemoteException;

    boolean b(int i) throws RemoteException;

    boolean b(int i, ISttObserver iSttObserver) throws RemoteException;

    boolean b(int i, String str, IBinder iBinder) throws RemoteException;

    boolean b(IChatObserver iChatObserver) throws RemoteException;

    boolean b(IRadioIntentObserver iRadioIntentObserver) throws RemoteException;

    boolean b(IVoiceObserver iVoiceObserver) throws RemoteException;

    List<SpeakerRole> c() throws RemoteException;

    boolean c(int i) throws RemoteException;

    boolean c(int i, String str, IBinder iBinder) throws RemoteException;

    int d() throws RemoteException;

    boolean d(int i) throws RemoteException;

    List<ContactInfo> e(int i) throws RemoteException;

    boolean e() throws RemoteException;

    void f() throws RemoteException;

    boolean f(int i) throws RemoteException;

    boolean g() throws RemoteException;

    boolean h() throws RemoteException;

    boolean i() throws RemoteException;

    boolean j() throws RemoteException;

    public static abstract class Stub extends Binder implements IVoiceService {
        static final int A = 27;
        static final int B = 28;
        static final int C = 29;
        static final int D = 30;
        static final int E = 31;
        static final int F = 32;
        static final int G = 33;
        static final int H = 34;
        private static final String I = "ecarx.voiceservice.IVoiceService";
        static final int a = 1;
        static final int b = 2;
        static final int c = 3;
        static final int d = 4;
        static final int e = 5;
        static final int f = 6;
        static final int g = 7;
        static final int h = 8;
        static final int i = 9;
        static final int j = 10;
        static final int k = 11;
        static final int l = 12;
        static final int m = 13;
        static final int n = 14;
        static final int o = 15;
        static final int p = 16;
        static final int q = 17;
        static final int r = 18;
        static final int s = 19;
        static final int t = 20;
        static final int u = 21;
        static final int v = 22;
        static final int w = 23;
        static final int x = 24;
        static final int y = 25;
        static final int z = 26;

        public Stub() {
            attachInterface(this, I);
        }

        public static IVoiceService a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(I);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IVoiceService)) {
                return (IVoiceService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            switch (i2) {
                case 1:
                    parcel.enforceInterface(I);
                    boolean zA = a();
                    parcel2.writeNoException();
                    parcel2.writeInt(zA ? 1 : 0);
                    return true;
                case 2:
                    parcel.enforceInterface(I);
                    boolean zA2 = a(IVoiceObserver.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zA2 ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface(I);
                    boolean zB = b(IVoiceObserver.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zB ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface(I);
                    boolean zA3 = a(parcel.readInt(), parcel.readString(), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    parcel2.writeInt(zA3 ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface(I);
                    boolean zB2 = b(parcel.readInt(), parcel.readString(), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    parcel2.writeInt(zB2 ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface(I);
                    boolean zC = c(parcel.readInt(), parcel.readString(), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    parcel2.writeInt(zC ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface(I);
                    b();
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface(I);
                    List<SpeakerRole> listC = c();
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listC);
                    return true;
                case 9:
                    parcel.enforceInterface(I);
                    boolean zA4 = a(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zA4 ? 1 : 0);
                    return true;
                case 10:
                    parcel.enforceInterface(I);
                    int iD = d();
                    parcel2.writeNoException();
                    parcel2.writeInt(iD);
                    return true;
                case 11:
                    parcel.enforceInterface(I);
                    boolean zE = e();
                    parcel2.writeNoException();
                    parcel2.writeInt(zE ? 1 : 0);
                    return true;
                case 12:
                    parcel.enforceInterface(I);
                    boolean zA5 = a(parcel.readInt(), IMusicIntentObserver.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zA5 ? 1 : 0);
                    return true;
                case 13:
                    parcel.enforceInterface(I);
                    boolean zA6 = a(IMusicIntentObserver.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zA6 ? 1 : 0);
                    return true;
                case 14:
                    parcel.enforceInterface(I);
                    boolean zA7 = a(IRadioIntentObserver.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zA7 ? 1 : 0);
                    return true;
                case 15:
                    parcel.enforceInterface(I);
                    boolean zB3 = b(IRadioIntentObserver.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zB3 ? 1 : 0);
                    return true;
                case 16:
                    parcel.enforceInterface(I);
                    boolean zA8 = a(IChatObserver.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zA8 ? 1 : 0);
                    return true;
                case 17:
                    parcel.enforceInterface(I);
                    boolean zB4 = b(IChatObserver.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zB4 ? 1 : 0);
                    return true;
                case 18:
                    parcel.enforceInterface(I);
                    boolean zA9 = a(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zA9 ? 1 : 0);
                    return true;
                case 19:
                    parcel.enforceInterface(I);
                    boolean zA10 = a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zA10 ? 1 : 0);
                    return true;
                case 20:
                    parcel.enforceInterface(I);
                    boolean zA11 = a(parcel.readInt(), ISttObserver.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zA11 ? 1 : 0);
                    return true;
                case 21:
                    parcel.enforceInterface(I);
                    boolean zB5 = b(parcel.readInt(), ISttObserver.Stub.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zB5 ? 1 : 0);
                    return true;
                case 22:
                    parcel.enforceInterface(I);
                    boolean zB6 = b(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zB6 ? 1 : 0);
                    return true;
                case 23:
                    parcel.enforceInterface(I);
                    boolean zC2 = c(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zC2 ? 1 : 0);
                    return true;
                case 24:
                    parcel.enforceInterface(I);
                    boolean zD = d(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zD ? 1 : 0);
                    return true;
                case 25:
                    parcel.enforceInterface(I);
                    f();
                    parcel2.writeNoException();
                    return true;
                case 26:
                    parcel.enforceInterface(I);
                    List<ContactInfo> listE = e(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listE);
                    return true;
                case 27:
                    parcel.enforceInterface(I);
                    boolean zA12 = a(parcel.createTypedArrayList(ContactInfo.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zA12 ? 1 : 0);
                    return true;
                case 28:
                    parcel.enforceInterface(I);
                    boolean zA13 = a(parcel.readInt(), parcel.readInt(), parcel.createTypedArrayList(ContactInfo.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zA13 ? 1 : 0);
                    return true;
                case 29:
                    parcel.enforceInterface(I);
                    boolean zF = f(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zF ? 1 : 0);
                    return true;
                case 30:
                    parcel.enforceInterface(I);
                    boolean zG = g();
                    parcel2.writeNoException();
                    parcel2.writeInt(zG ? 1 : 0);
                    return true;
                case 31:
                    parcel.enforceInterface(I);
                    boolean zA14 = a(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zA14 ? 1 : 0);
                    return true;
                case 32:
                    parcel.enforceInterface(I);
                    boolean zH = h();
                    parcel2.writeNoException();
                    parcel2.writeInt(zH ? 1 : 0);
                    return true;
                case 33:
                    parcel.enforceInterface(I);
                    boolean zI = i();
                    parcel2.writeNoException();
                    parcel2.writeInt(zI ? 1 : 0);
                    return true;
                case 34:
                    parcel.enforceInterface(I);
                    boolean zJ = j();
                    parcel2.writeNoException();
                    parcel2.writeInt(zJ ? 1 : 0);
                    return true;
                case 1598968902:
                    parcel2.writeString(I);
                    return true;
                default:
                    return super.onTransact(i2, parcel, parcel2, i3);
            }
        }

        private static class Proxy implements IVoiceService {
            private IBinder a;

            Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public String k() {
                return Stub.I;
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean a(IVoiceObserver iVoiceObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeStrongBinder(iVoiceObserver != null ? iVoiceObserver.asBinder() : null);
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean b(IVoiceObserver iVoiceObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeStrongBinder(iVoiceObserver != null ? iVoiceObserver.asBinder() : null);
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean a(int i, String str, IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean b(int i, String str, IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean c(int i, String str, IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public void b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    this.a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public List<SpeakerRole> c() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    this.a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(SpeakerRole.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean a(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeInt(i);
                    this.a.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public int d() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    this.a.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean e() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    this.a.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean a(int i, IMusicIntentObserver iMusicIntentObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iMusicIntentObserver != null ? iMusicIntentObserver.asBinder() : null);
                    this.a.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean a(IMusicIntentObserver iMusicIntentObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeStrongBinder(iMusicIntentObserver != null ? iMusicIntentObserver.asBinder() : null);
                    this.a.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean a(IRadioIntentObserver iRadioIntentObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeStrongBinder(iRadioIntentObserver != null ? iRadioIntentObserver.asBinder() : null);
                    this.a.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean b(IRadioIntentObserver iRadioIntentObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeStrongBinder(iRadioIntentObserver != null ? iRadioIntentObserver.asBinder() : null);
                    this.a.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean a(IChatObserver iChatObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeStrongBinder(iChatObserver != null ? iChatObserver.asBinder() : null);
                    this.a.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean b(IChatObserver iChatObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeStrongBinder(iChatObserver != null ? iChatObserver.asBinder() : null);
                    this.a.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean a(int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.a.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeString(str);
                    this.a.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean a(int i, ISttObserver iSttObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iSttObserver != null ? iSttObserver.asBinder() : null);
                    this.a.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean b(int i, ISttObserver iSttObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iSttObserver != null ? iSttObserver.asBinder() : null);
                    this.a.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean b(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeInt(i);
                    this.a.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean c(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeInt(i);
                    this.a.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean d(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeInt(i);
                    this.a.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public void f() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    this.a.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public List<ContactInfo> e(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeInt(i);
                    this.a.transact(26, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(ContactInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean a(List<ContactInfo> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeTypedList(list);
                    this.a.transact(27, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean a(int i, int i2, List<ContactInfo> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeTypedList(list);
                    this.a.transact(28, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean f(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeInt(i);
                    this.a.transact(29, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean g() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    this.a.transact(30, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean a(String str, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.a.transact(31, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean h() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    this.a.transact(32, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean i() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    this.a.transact(33, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ecarx.voiceservice.IVoiceService
            public boolean j() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.I);
                    this.a.transact(34, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
