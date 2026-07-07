package vendor.lge.hardware.automotive.vehicle.geely.V2_0;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class GeelyProto {

    public interface PublicAttrValueOrBuilder extends MessageLiteOrBuilder {
        Availability getAvailability();

        PublicAttrValue.DataCase getDataCase();

        double getDoubleArrayData(int i);

        int getDoubleArrayDataCount();

        List<Double> getDoubleArrayDataList();

        double getDoubleData();

        int getFormat();

        int getInt32Data();

        int getLevel();

        int getStatus();

        String getStringData();

        ByteString getStringDataBytes();

        boolean hasAvailability();

        boolean hasDoubleData();

        boolean hasFormat();

        boolean hasInt32Data();

        boolean hasLevel();

        boolean hasStatus();

        boolean hasStringData();
    }

    private GeelyProto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite registry) {
    }

    public enum Availability implements Internal.EnumLite {
        NOT_AVAILABLE(0),
        ACTIVE(1),
        NOT_ACTIVE(2),
        ERROR(3);

        public static final int ACTIVE_VALUE = 1;
        public static final int ERROR_VALUE = 3;
        public static final int NOT_ACTIVE_VALUE = 2;
        public static final int NOT_AVAILABLE_VALUE = 0;
        private static final Internal.EnumLiteMap<Availability> internalValueMap = new Internal.EnumLiteMap<Availability>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.Availability.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public Availability findValueByNumber(int number) {
                return Availability.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static Availability valueOf(int value) {
            return forNumber(value);
        }

        public static Availability forNumber(int value) {
            switch (value) {
                case 0:
                    return NOT_AVAILABLE;
                case 1:
                    return ACTIVE;
                case 2:
                    return NOT_ACTIVE;
                case 3:
                    return ERROR;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<Availability> internalGetValueMap() {
            return internalValueMap;
        }

        Availability(int value) {
            this.value = value;
        }
    }

    public enum DataOnOffValues implements Internal.EnumLite {
        DATA_OFF(0),
        DATA_ON(1);

        public static final int DATA_OFF_VALUE = 0;
        public static final int DATA_ON_VALUE = 1;
        private static final Internal.EnumLiteMap<DataOnOffValues> internalValueMap = new Internal.EnumLiteMap<DataOnOffValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.DataOnOffValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DataOnOffValues findValueByNumber(int number) {
                return DataOnOffValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static DataOnOffValues valueOf(int value) {
            return forNumber(value);
        }

        public static DataOnOffValues forNumber(int value) {
            switch (value) {
                case 0:
                    return DATA_OFF;
                case 1:
                    return DATA_ON;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DataOnOffValues> internalGetValueMap() {
            return internalValueMap;
        }

        DataOnOffValues(int value) {
            this.value = value;
        }
    }

    public enum HomeSafeLightValues implements Internal.EnumLite {
        HOMESAFE_OFF(0),
        HOMESAFE_30SEC(1),
        HOMESAFE_60SEC(2),
        HOMESAFE_90SEC(3);

        public static final int HOMESAFE_30SEC_VALUE = 1;
        public static final int HOMESAFE_60SEC_VALUE = 2;
        public static final int HOMESAFE_90SEC_VALUE = 3;
        public static final int HOMESAFE_OFF_VALUE = 0;
        private static final Internal.EnumLiteMap<HomeSafeLightValues> internalValueMap = new Internal.EnumLiteMap<HomeSafeLightValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.HomeSafeLightValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public HomeSafeLightValues findValueByNumber(int number) {
                return HomeSafeLightValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static HomeSafeLightValues valueOf(int value) {
            return forNumber(value);
        }

        public static HomeSafeLightValues forNumber(int value) {
            switch (value) {
                case 0:
                    return HOMESAFE_OFF;
                case 1:
                    return HOMESAFE_30SEC;
                case 2:
                    return HOMESAFE_60SEC;
                case 3:
                    return HOMESAFE_90SEC;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<HomeSafeLightValues> internalGetValueMap() {
            return internalValueMap;
        }

        HomeSafeLightValues(int value) {
            this.value = value;
        }
    }

    public enum ActiveHighBeamValues implements Internal.EnumLite {
        ACTHIGHBEAM_SLOW(0),
        ACTHIGHBEAM_NORMAL(1),
        ACTHIGHBEAM_FAST(2);

        public static final int ACTHIGHBEAM_FAST_VALUE = 2;
        public static final int ACTHIGHBEAM_NORMAL_VALUE = 1;
        public static final int ACTHIGHBEAM_SLOW_VALUE = 0;
        private static final Internal.EnumLiteMap<ActiveHighBeamValues> internalValueMap = new Internal.EnumLiteMap<ActiveHighBeamValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.ActiveHighBeamValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ActiveHighBeamValues findValueByNumber(int number) {
                return ActiveHighBeamValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static ActiveHighBeamValues valueOf(int value) {
            return forNumber(value);
        }

        public static ActiveHighBeamValues forNumber(int value) {
            switch (value) {
                case 0:
                    return ACTHIGHBEAM_SLOW;
                case 1:
                    return ACTHIGHBEAM_NORMAL;
                case 2:
                    return ACTHIGHBEAM_FAST;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<ActiveHighBeamValues> internalGetValueMap() {
            return internalValueMap;
        }

        ActiveHighBeamValues(int value) {
            this.value = value;
        }
    }

    public enum AutoLightValues implements Internal.EnumLite {
        AUTOLIGHT_LATER(0),
        AUTOLIGHT_NORMAL(1),
        AUTOLIGHT_EARLIER(2);

        public static final int AUTOLIGHT_EARLIER_VALUE = 2;
        public static final int AUTOLIGHT_LATER_VALUE = 0;
        public static final int AUTOLIGHT_NORMAL_VALUE = 1;
        private static final Internal.EnumLiteMap<AutoLightValues> internalValueMap = new Internal.EnumLiteMap<AutoLightValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.AutoLightValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AutoLightValues findValueByNumber(int number) {
                return AutoLightValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static AutoLightValues valueOf(int value) {
            return forNumber(value);
        }

        public static AutoLightValues forNumber(int value) {
            switch (value) {
                case 0:
                    return AUTOLIGHT_LATER;
                case 1:
                    return AUTOLIGHT_NORMAL;
                case 2:
                    return AUTOLIGHT_EARLIER;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<AutoLightValues> internalGetValueMap() {
            return internalValueMap;
        }

        AutoLightValues(int value) {
            this.value = value;
        }
    }

    public enum AmbLightIntValues implements Internal.EnumLite {
        AMB_INT_OFF(0),
        AMB_INT_LOW(1),
        AMB_INT_HIGH(2);

        public static final int AMB_INT_HIGH_VALUE = 2;
        public static final int AMB_INT_LOW_VALUE = 1;
        public static final int AMB_INT_OFF_VALUE = 0;
        private static final Internal.EnumLiteMap<AmbLightIntValues> internalValueMap = new Internal.EnumLiteMap<AmbLightIntValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.AmbLightIntValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AmbLightIntValues findValueByNumber(int number) {
                return AmbLightIntValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static AmbLightIntValues valueOf(int value) {
            return forNumber(value);
        }

        public static AmbLightIntValues forNumber(int value) {
            switch (value) {
                case 0:
                    return AMB_INT_OFF;
                case 1:
                    return AMB_INT_LOW;
                case 2:
                    return AMB_INT_HIGH;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<AmbLightIntValues> internalGetValueMap() {
            return internalValueMap;
        }

        AmbLightIntValues(int value) {
            this.value = value;
        }
    }

    public enum AmbLightLevelValues implements Internal.EnumLite {
        AMB_LEV_FULL(0),
        AMB_LEV_REDUCED(1);

        public static final int AMB_LEV_FULL_VALUE = 0;
        public static final int AMB_LEV_REDUCED_VALUE = 1;
        private static final Internal.EnumLiteMap<AmbLightLevelValues> internalValueMap = new Internal.EnumLiteMap<AmbLightLevelValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.AmbLightLevelValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AmbLightLevelValues findValueByNumber(int number) {
                return AmbLightLevelValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static AmbLightLevelValues valueOf(int value) {
            return forNumber(value);
        }

        public static AmbLightLevelValues forNumber(int value) {
            switch (value) {
                case 0:
                    return AMB_LEV_FULL;
                case 1:
                    return AMB_LEV_REDUCED;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<AmbLightLevelValues> internalGetValueMap() {
            return internalValueMap;
        }

        AmbLightLevelValues(int value) {
            this.value = value;
        }
    }

    public enum Adjustment implements Internal.EnumLite {
        NONE(0),
        MANUALLY(1),
        AUTOMATICALLY(2);

        public static final int AUTOMATICALLY_VALUE = 2;
        public static final int MANUALLY_VALUE = 1;
        public static final int NONE_VALUE = 0;
        private static final Internal.EnumLiteMap<Adjustment> internalValueMap = new Internal.EnumLiteMap<Adjustment>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.Adjustment.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public Adjustment findValueByNumber(int number) {
                return Adjustment.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static Adjustment valueOf(int value) {
            return forNumber(value);
        }

        public static Adjustment forNumber(int value) {
            switch (value) {
                case 0:
                    return NONE;
                case 1:
                    return MANUALLY;
                case 2:
                    return AUTOMATICALLY;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<Adjustment> internalGetValueMap() {
            return internalValueMap;
        }

        Adjustment(int value) {
            this.value = value;
        }
    }

    public enum ClockAdjustment implements Internal.EnumLite {
        Manually_GPS(1),
        Automatically_GPS(2),
        Manually_Navi(3),
        Automatically_Navi(4);

        public static final int Automatically_GPS_VALUE = 2;
        public static final int Automatically_Navi_VALUE = 4;
        public static final int Manually_GPS_VALUE = 1;
        public static final int Manually_Navi_VALUE = 3;
        private static final Internal.EnumLiteMap<ClockAdjustment> internalValueMap = new Internal.EnumLiteMap<ClockAdjustment>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.ClockAdjustment.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ClockAdjustment findValueByNumber(int number) {
                return ClockAdjustment.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static ClockAdjustment valueOf(int value) {
            return forNumber(value);
        }

        public static ClockAdjustment forNumber(int value) {
            switch (value) {
                case 1:
                    return Manually_GPS;
                case 2:
                    return Automatically_GPS;
                case 3:
                    return Manually_Navi;
                case 4:
                    return Automatically_Navi;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<ClockAdjustment> internalGetValueMap() {
            return internalValueMap;
        }

        ClockAdjustment(int value) {
            this.value = value;
        }
    }

    public enum DayModeValues implements Internal.EnumLite {
        DAYMODE_DARK(0),
        DAYMODE_BRIGHT(1),
        DAYMODE_AUTO(2);

        public static final int DAYMODE_AUTO_VALUE = 2;
        public static final int DAYMODE_BRIGHT_VALUE = 1;
        public static final int DAYMODE_DARK_VALUE = 0;
        private static final Internal.EnumLiteMap<DayModeValues> internalValueMap = new Internal.EnumLiteMap<DayModeValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.DayModeValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DayModeValues findValueByNumber(int number) {
                return DayModeValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static DayModeValues valueOf(int value) {
            return forNumber(value);
        }

        public static DayModeValues forNumber(int value) {
            switch (value) {
                case 0:
                    return DAYMODE_DARK;
                case 1:
                    return DAYMODE_BRIGHT;
                case 2:
                    return DAYMODE_AUTO;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DayModeValues> internalGetValueMap() {
            return internalValueMap;
        }

        DayModeValues(int value) {
            this.value = value;
        }
    }

    public enum AEBSettingsValues implements Internal.EnumLite {
        AEB_LOSNVTY(0),
        AEB_NORMSNVTY(1),
        AEB_HISNVTY(2);

        public static final int AEB_HISNVTY_VALUE = 2;
        public static final int AEB_LOSNVTY_VALUE = 0;
        public static final int AEB_NORMSNVTY_VALUE = 1;
        private static final Internal.EnumLiteMap<AEBSettingsValues> internalValueMap = new Internal.EnumLiteMap<AEBSettingsValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.AEBSettingsValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AEBSettingsValues findValueByNumber(int number) {
                return AEBSettingsValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static AEBSettingsValues valueOf(int value) {
            return forNumber(value);
        }

        public static AEBSettingsValues forNumber(int value) {
            switch (value) {
                case 0:
                    return AEB_LOSNVTY;
                case 1:
                    return AEB_NORMSNVTY;
                case 2:
                    return AEB_HISNVTY;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<AEBSettingsValues> internalGetValueMap() {
            return internalValueMap;
        }

        AEBSettingsValues(int value) {
            this.value = value;
        }
    }

    public enum RemoteUnlockValues implements Internal.EnumLite {
        REMOTEUNLCK_UNLCKCEN(0),
        REMOTEUNLCK_UNLCKSTEP2(1);

        public static final int REMOTEUNLCK_UNLCKCEN_VALUE = 0;
        public static final int REMOTEUNLCK_UNLCKSTEP2_VALUE = 1;
        private static final Internal.EnumLiteMap<RemoteUnlockValues> internalValueMap = new Internal.EnumLiteMap<RemoteUnlockValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.RemoteUnlockValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public RemoteUnlockValues findValueByNumber(int number) {
                return RemoteUnlockValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static RemoteUnlockValues valueOf(int value) {
            return forNumber(value);
        }

        public static RemoteUnlockValues forNumber(int value) {
            switch (value) {
                case 0:
                    return REMOTEUNLCK_UNLCKCEN;
                case 1:
                    return REMOTEUNLCK_UNLCKSTEP2;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<RemoteUnlockValues> internalGetValueMap() {
            return internalValueMap;
        }

        RemoteUnlockValues(int value) {
            this.value = value;
        }
    }

    public enum KeylessUnlockValues implements Internal.EnumLite {
        KEYLESSUNLCK_UNLCKCEN(0),
        KEYLESSUNLCK_UNLCKIND(1);

        public static final int KEYLESSUNLCK_UNLCKCEN_VALUE = 0;
        public static final int KEYLESSUNLCK_UNLCKIND_VALUE = 1;
        private static final Internal.EnumLiteMap<KeylessUnlockValues> internalValueMap = new Internal.EnumLiteMap<KeylessUnlockValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.KeylessUnlockValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public KeylessUnlockValues findValueByNumber(int number) {
                return KeylessUnlockValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static KeylessUnlockValues valueOf(int value) {
            return forNumber(value);
        }

        public static KeylessUnlockValues forNumber(int value) {
            switch (value) {
                case 0:
                    return KEYLESSUNLCK_UNLCKCEN;
                case 1:
                    return KEYLESSUNLCK_UNLCKIND;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<KeylessUnlockValues> internalGetValueMap() {
            return internalValueMap;
        }

        KeylessUnlockValues(int value) {
            this.value = value;
        }
    }

    public enum iTPMSStrtCalValues implements Internal.EnumLite {
        ITPMS_STRTCAL_NOCAL(0),
        ITPMS_STRTCAL_CAL(1);

        public static final int ITPMS_STRTCAL_CAL_VALUE = 1;
        public static final int ITPMS_STRTCAL_NOCAL_VALUE = 0;
        private static final Internal.EnumLiteMap<iTPMSStrtCalValues> internalValueMap = new Internal.EnumLiteMap<iTPMSStrtCalValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.iTPMSStrtCalValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public iTPMSStrtCalValues findValueByNumber(int number) {
                return iTPMSStrtCalValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static iTPMSStrtCalValues valueOf(int value) {
            return forNumber(value);
        }

        public static iTPMSStrtCalValues forNumber(int value) {
            switch (value) {
                case 0:
                    return ITPMS_STRTCAL_NOCAL;
                case 1:
                    return ITPMS_STRTCAL_CAL;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<iTPMSStrtCalValues> internalGetValueMap() {
            return internalValueMap;
        }

        iTPMSStrtCalValues(int value) {
            this.value = value;
        }
    }

    public enum iTPMSCalStsValues implements Internal.EnumLite {
        ITPMS_CALSTS_NOCAL(0),
        ITPMS_CALSTS_CALCMF(1),
        ITPMS_CALSTS_CALREQ(2),
        ITPMS_CALSTS_CALSTRT(3),
        ITPMS_CALSTS_CALON(4),
        ITPMS_CALSTS_CALFAILD(5);

        public static final int ITPMS_CALSTS_CALCMF_VALUE = 1;
        public static final int ITPMS_CALSTS_CALFAILD_VALUE = 5;
        public static final int ITPMS_CALSTS_CALON_VALUE = 4;
        public static final int ITPMS_CALSTS_CALREQ_VALUE = 2;
        public static final int ITPMS_CALSTS_CALSTRT_VALUE = 3;
        public static final int ITPMS_CALSTS_NOCAL_VALUE = 0;
        private static final Internal.EnumLiteMap<iTPMSCalStsValues> internalValueMap = new Internal.EnumLiteMap<iTPMSCalStsValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.iTPMSCalStsValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public iTPMSCalStsValues findValueByNumber(int number) {
                return iTPMSCalStsValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static iTPMSCalStsValues valueOf(int value) {
            return forNumber(value);
        }

        public static iTPMSCalStsValues forNumber(int value) {
            switch (value) {
                case 0:
                    return ITPMS_CALSTS_NOCAL;
                case 1:
                    return ITPMS_CALSTS_CALCMF;
                case 2:
                    return ITPMS_CALSTS_CALREQ;
                case 3:
                    return ITPMS_CALSTS_CALSTRT;
                case 4:
                    return ITPMS_CALSTS_CALON;
                case 5:
                    return ITPMS_CALSTS_CALFAILD;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<iTPMSCalStsValues> internalGetValueMap() {
            return internalValueMap;
        }

        iTPMSCalStsValues(int value) {
            this.value = value;
        }
    }

    public enum MirrorAutoDimValues implements Internal.EnumLite {
        MIRAUTODIM_NORMAL(0),
        MIRAUTODIM_DARK(1),
        MIRAUTODIM_LIGHT(2);

        public static final int MIRAUTODIM_DARK_VALUE = 1;
        public static final int MIRAUTODIM_LIGHT_VALUE = 2;
        public static final int MIRAUTODIM_NORMAL_VALUE = 0;
        private static final Internal.EnumLiteMap<MirrorAutoDimValues> internalValueMap = new Internal.EnumLiteMap<MirrorAutoDimValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.MirrorAutoDimValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public MirrorAutoDimValues findValueByNumber(int number) {
                return MirrorAutoDimValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static MirrorAutoDimValues valueOf(int value) {
            return forNumber(value);
        }

        public static MirrorAutoDimValues forNumber(int value) {
            switch (value) {
                case 0:
                    return MIRAUTODIM_NORMAL;
                case 1:
                    return MIRAUTODIM_DARK;
                case 2:
                    return MIRAUTODIM_LIGHT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<MirrorAutoDimValues> internalGetValueMap() {
            return internalValueMap;
        }

        MirrorAutoDimValues(int value) {
            this.value = value;
        }
    }

    public enum MirrorsDippingValues implements Internal.EnumLite {
        MIRDIPPING_OFF(0),
        MIRDIPPING_DRIVER(1),
        MIRDIPPING_PASSENGER(2),
        MIRDIPPING_BOTH(3);

        public static final int MIRDIPPING_BOTH_VALUE = 3;
        public static final int MIRDIPPING_DRIVER_VALUE = 1;
        public static final int MIRDIPPING_OFF_VALUE = 0;
        public static final int MIRDIPPING_PASSENGER_VALUE = 2;
        private static final Internal.EnumLiteMap<MirrorsDippingValues> internalValueMap = new Internal.EnumLiteMap<MirrorsDippingValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.MirrorsDippingValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public MirrorsDippingValues findValueByNumber(int number) {
                return MirrorsDippingValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static MirrorsDippingValues valueOf(int value) {
            return forNumber(value);
        }

        public static MirrorsDippingValues forNumber(int value) {
            switch (value) {
                case 0:
                    return MIRDIPPING_OFF;
                case 1:
                    return MIRDIPPING_DRIVER;
                case 2:
                    return MIRDIPPING_PASSENGER;
                case 3:
                    return MIRDIPPING_BOTH;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<MirrorsDippingValues> internalGetValueMap() {
            return internalValueMap;
        }

        MirrorsDippingValues(int value) {
            this.value = value;
        }
    }

    public enum LKAModeValues implements Internal.EnumLite {
        LKAMODE_WARNANDINTV(0),
        LKAMODE_INTV(1),
        LKAMODE_WARN(2);

        public static final int LKAMODE_INTV_VALUE = 1;
        public static final int LKAMODE_WARNANDINTV_VALUE = 0;
        public static final int LKAMODE_WARN_VALUE = 2;
        private static final Internal.EnumLiteMap<LKAModeValues> internalValueMap = new Internal.EnumLiteMap<LKAModeValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.LKAModeValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public LKAModeValues findValueByNumber(int number) {
                return LKAModeValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static LKAModeValues valueOf(int value) {
            return forNumber(value);
        }

        public static LKAModeValues forNumber(int value) {
            switch (value) {
                case 0:
                    return LKAMODE_WARNANDINTV;
                case 1:
                    return LKAMODE_INTV;
                case 2:
                    return LKAMODE_WARN;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<LKAModeValues> internalGetValueMap() {
            return internalValueMap;
        }

        LKAModeValues(int value) {
            this.value = value;
        }
    }

    public enum SteeringValues implements Internal.EnumLite {
        STEER_HIGH(1),
        STEER_MEDIUM(2),
        STEER_LOW(3);

        public static final int STEER_HIGH_VALUE = 1;
        public static final int STEER_LOW_VALUE = 3;
        public static final int STEER_MEDIUM_VALUE = 2;
        private static final Internal.EnumLiteMap<SteeringValues> internalValueMap = new Internal.EnumLiteMap<SteeringValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.SteeringValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SteeringValues findValueByNumber(int number) {
                return SteeringValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static SteeringValues valueOf(int value) {
            return forNumber(value);
        }

        public static SteeringValues forNumber(int value) {
            switch (value) {
                case 1:
                    return STEER_HIGH;
                case 2:
                    return STEER_MEDIUM;
                case 3:
                    return STEER_LOW;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SteeringValues> internalGetValueMap() {
            return internalValueMap;
        }

        SteeringValues(int value) {
            this.value = value;
        }
    }

    public enum AMLExperienceSetValues implements Internal.EnumLite {
        AML_EXP_NOTPUSHED(0),
        AML_EXP_PUSHED(1);

        public static final int AML_EXP_NOTPUSHED_VALUE = 0;
        public static final int AML_EXP_PUSHED_VALUE = 1;
        private static final Internal.EnumLiteMap<AMLExperienceSetValues> internalValueMap = new Internal.EnumLiteMap<AMLExperienceSetValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.AMLExperienceSetValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AMLExperienceSetValues findValueByNumber(int number) {
                return AMLExperienceSetValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static AMLExperienceSetValues valueOf(int value) {
            return forNumber(value);
        }

        public static AMLExperienceSetValues forNumber(int value) {
            switch (value) {
                case 0:
                    return AML_EXP_NOTPUSHED;
                case 1:
                    return AML_EXP_PUSHED;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<AMLExperienceSetValues> internalGetValueMap() {
            return internalValueMap;
        }

        AMLExperienceSetValues(int value) {
            this.value = value;
        }
    }

    public enum AMLMainColorSetValues implements Internal.EnumLite {
        AML_MAIN_COL_THEMES(0),
        AML_MAIN_COL_DRIVEMODE(1),
        AML_MAIN_COL_SETCOLOR(2);

        public static final int AML_MAIN_COL_DRIVEMODE_VALUE = 1;
        public static final int AML_MAIN_COL_SETCOLOR_VALUE = 2;
        public static final int AML_MAIN_COL_THEMES_VALUE = 0;
        private static final Internal.EnumLiteMap<AMLMainColorSetValues> internalValueMap = new Internal.EnumLiteMap<AMLMainColorSetValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.AMLMainColorSetValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AMLMainColorSetValues findValueByNumber(int number) {
                return AMLMainColorSetValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static AMLMainColorSetValues valueOf(int value) {
            return forNumber(value);
        }

        public static AMLMainColorSetValues forNumber(int value) {
            switch (value) {
                case 0:
                    return AML_MAIN_COL_THEMES;
                case 1:
                    return AML_MAIN_COL_DRIVEMODE;
                case 2:
                    return AML_MAIN_COL_SETCOLOR;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<AMLMainColorSetValues> internalGetValueMap() {
            return internalValueMap;
        }

        AMLMainColorSetValues(int value) {
            this.value = value;
        }
    }

    public enum AMLBriStatSetValues implements Internal.EnumLite {
        AML_BRISTAT_UNUSED(0),
        AML_BRISTAT_OFF(1),
        AML_BRISTAT_LOW(2),
        AML_BRISTAT_HIGH(3);

        public static final int AML_BRISTAT_HIGH_VALUE = 3;
        public static final int AML_BRISTAT_LOW_VALUE = 2;
        public static final int AML_BRISTAT_OFF_VALUE = 1;
        public static final int AML_BRISTAT_UNUSED_VALUE = 0;
        private static final Internal.EnumLiteMap<AMLBriStatSetValues> internalValueMap = new Internal.EnumLiteMap<AMLBriStatSetValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.AMLBriStatSetValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AMLBriStatSetValues findValueByNumber(int number) {
                return AMLBriStatSetValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static AMLBriStatSetValues valueOf(int value) {
            return forNumber(value);
        }

        public static AMLBriStatSetValues forNumber(int value) {
            switch (value) {
                case 0:
                    return AML_BRISTAT_UNUSED;
                case 1:
                    return AML_BRISTAT_OFF;
                case 2:
                    return AML_BRISTAT_LOW;
                case 3:
                    return AML_BRISTAT_HIGH;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<AMLBriStatSetValues> internalGetValueMap() {
            return internalValueMap;
        }

        AMLBriStatSetValues(int value) {
            this.value = value;
        }
    }

    public enum AMLBriDrivSetValues implements Internal.EnumLite {
        AML_BRIDRIV_UNUSED(0),
        AML_BRIDRIV_OFF(1),
        AML_BRIDRIV_LOW(2),
        AML_BRIDRIV_HIGH(3);

        public static final int AML_BRIDRIV_HIGH_VALUE = 3;
        public static final int AML_BRIDRIV_LOW_VALUE = 2;
        public static final int AML_BRIDRIV_OFF_VALUE = 1;
        public static final int AML_BRIDRIV_UNUSED_VALUE = 0;
        private static final Internal.EnumLiteMap<AMLBriDrivSetValues> internalValueMap = new Internal.EnumLiteMap<AMLBriDrivSetValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.AMLBriDrivSetValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AMLBriDrivSetValues findValueByNumber(int number) {
                return AMLBriDrivSetValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static AMLBriDrivSetValues valueOf(int value) {
            return forNumber(value);
        }

        public static AMLBriDrivSetValues forNumber(int value) {
            switch (value) {
                case 0:
                    return AML_BRIDRIV_UNUSED;
                case 1:
                    return AML_BRIDRIV_OFF;
                case 2:
                    return AML_BRIDRIV_LOW;
                case 3:
                    return AML_BRIDRIV_HIGH;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<AMLBriDrivSetValues> internalGetValueMap() {
            return internalValueMap;
        }

        AMLBriDrivSetValues(int value) {
            this.value = value;
        }
    }

    public enum DMStateValues implements Internal.EnumLite {
        DM_STATE_NOTSELECTED(0),
        DM_STATE_SELECTED(1);

        public static final int DM_STATE_NOTSELECTED_VALUE = 0;
        public static final int DM_STATE_SELECTED_VALUE = 1;
        private static final Internal.EnumLiteMap<DMStateValues> internalValueMap = new Internal.EnumLiteMap<DMStateValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.DMStateValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DMStateValues findValueByNumber(int number) {
                return DMStateValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static DMStateValues valueOf(int value) {
            return forNumber(value);
        }

        public static DMStateValues forNumber(int value) {
            switch (value) {
                case 0:
                    return DM_STATE_NOTSELECTED;
                case 1:
                    return DM_STATE_SELECTED;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DMStateValues> internalGetValueMap() {
            return internalValueMap;
        }

        DMStateValues(int value) {
            this.value = value;
        }
    }

    public enum DMSelectedValues implements Internal.EnumLite {
        DM_SEL_ECO(1),
        DM_SEL_COMFORT(2),
        DM_SEL_DYNAMIC(3),
        DM_SEL_XC(4),
        DM_SEL_HDC(5),
        DM_SEL_PURE(6),
        DM_SEL_HYBRID(7),
        DM_SEL_POWER(8),
        DM_SEL_ECO_HEV_PHEV(9),
        DM_SEL_COMFORT_HEV(10);

        public static final int DM_SEL_COMFORT_HEV_VALUE = 10;
        public static final int DM_SEL_COMFORT_VALUE = 2;
        public static final int DM_SEL_DYNAMIC_VALUE = 3;
        public static final int DM_SEL_ECO_HEV_PHEV_VALUE = 9;
        public static final int DM_SEL_ECO_VALUE = 1;
        public static final int DM_SEL_HDC_VALUE = 5;
        public static final int DM_SEL_HYBRID_VALUE = 7;
        public static final int DM_SEL_POWER_VALUE = 8;
        public static final int DM_SEL_PURE_VALUE = 6;
        public static final int DM_SEL_XC_VALUE = 4;
        private static final Internal.EnumLiteMap<DMSelectedValues> internalValueMap = new Internal.EnumLiteMap<DMSelectedValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.DMSelectedValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DMSelectedValues findValueByNumber(int number) {
                return DMSelectedValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static DMSelectedValues valueOf(int value) {
            return forNumber(value);
        }

        public static DMSelectedValues forNumber(int value) {
            switch (value) {
                case 1:
                    return DM_SEL_ECO;
                case 2:
                    return DM_SEL_COMFORT;
                case 3:
                    return DM_SEL_DYNAMIC;
                case 4:
                    return DM_SEL_XC;
                case 5:
                    return DM_SEL_HDC;
                case 6:
                    return DM_SEL_PURE;
                case 7:
                    return DM_SEL_HYBRID;
                case 8:
                    return DM_SEL_POWER;
                case 9:
                    return DM_SEL_ECO_HEV_PHEV;
                case 10:
                    return DM_SEL_COMFORT_HEV;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DMSelectedValues> internalGetValueMap() {
            return internalValueMap;
        }

        DMSelectedValues(int value) {
            this.value = value;
        }
    }

    public enum TCDataValues implements Internal.EnumLite {
        TC_L_100KM(0),
        TC_KM_L(1),
        TC_MPG_US(2),
        TC_MPG_UK(3);

        public static final int TC_KM_L_VALUE = 1;
        public static final int TC_L_100KM_VALUE = 0;
        public static final int TC_MPG_UK_VALUE = 3;
        public static final int TC_MPG_US_VALUE = 2;
        private static final Internal.EnumLiteMap<TCDataValues> internalValueMap = new Internal.EnumLiteMap<TCDataValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.TCDataValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public TCDataValues findValueByNumber(int number) {
                return TCDataValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static TCDataValues valueOf(int value) {
            return forNumber(value);
        }

        public static TCDataValues forNumber(int value) {
            switch (value) {
                case 0:
                    return TC_L_100KM;
                case 1:
                    return TC_KM_L;
                case 2:
                    return TC_MPG_US;
                case 3:
                    return TC_MPG_UK;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<TCDataValues> internalGetValueMap() {
            return internalValueMap;
        }

        TCDataValues(int value) {
            this.value = value;
        }
    }

    public enum DrivenDistanceValues implements Internal.EnumLite {
        DRV_DIS_KM_H(0),
        DRV_DIS_MPH(1);

        public static final int DRV_DIS_KM_H_VALUE = 0;
        public static final int DRV_DIS_MPH_VALUE = 1;
        private static final Internal.EnumLiteMap<DrivenDistanceValues> internalValueMap = new Internal.EnumLiteMap<DrivenDistanceValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.DrivenDistanceValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DrivenDistanceValues findValueByNumber(int number) {
                return DrivenDistanceValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static DrivenDistanceValues valueOf(int value) {
            return forNumber(value);
        }

        public static DrivenDistanceValues forNumber(int value) {
            switch (value) {
                case 0:
                    return DRV_DIS_KM_H;
                case 1:
                    return DRV_DIS_MPH;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DrivenDistanceValues> internalGetValueMap() {
            return internalValueMap;
        }

        DrivenDistanceValues(int value) {
            this.value = value;
        }
    }

    public enum TimeIndicationValues implements Internal.EnumLite {
        TIME_AM_PM(0),
        TIME_24H(1);

        public static final int TIME_24H_VALUE = 1;
        public static final int TIME_AM_PM_VALUE = 0;
        private static final Internal.EnumLiteMap<TimeIndicationValues> internalValueMap = new Internal.EnumLiteMap<TimeIndicationValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.TimeIndicationValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public TimeIndicationValues findValueByNumber(int number) {
                return TimeIndicationValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static TimeIndicationValues valueOf(int value) {
            return forNumber(value);
        }

        public static TimeIndicationValues forNumber(int value) {
            switch (value) {
                case 0:
                    return TIME_AM_PM;
                case 1:
                    return TIME_24H;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<TimeIndicationValues> internalGetValueMap() {
            return internalValueMap;
        }

        TimeIndicationValues(int value) {
            this.value = value;
        }
    }

    public enum DateFormatValues implements Internal.EnumLite {
        DATE_YYYY_MM_DD(0),
        DATE_DD_MM_YY(1);

        public static final int DATE_DD_MM_YY_VALUE = 1;
        public static final int DATE_YYYY_MM_DD_VALUE = 0;
        private static final Internal.EnumLiteMap<DateFormatValues> internalValueMap = new Internal.EnumLiteMap<DateFormatValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.DateFormatValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DateFormatValues findValueByNumber(int number) {
                return DateFormatValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static DateFormatValues valueOf(int value) {
            return forNumber(value);
        }

        public static DateFormatValues forNumber(int value) {
            switch (value) {
                case 0:
                    return DATE_YYYY_MM_DD;
                case 1:
                    return DATE_DD_MM_YY;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DateFormatValues> internalGetValueMap() {
            return internalValueMap;
        }

        DateFormatValues(int value) {
            this.value = value;
        }
    }

    public enum iTPMSWarning implements Internal.EnumLite {
        ITPMS_WARN_NOWARN(0),
        ITPMS_WARN_CMNWARN(1),
        ITPMS_WARN_WARNFL(2),
        ITPMS_WARN_WARNFR(3),
        ITPMS_WARN_WARNRL(4),
        ITPMS_WARN_WARNRR(5),
        ITPMS_WARN_SYSUNAVI(6),
        ITPMS_WARN_SYSFAILR(7);

        public static final int ITPMS_WARN_CMNWARN_VALUE = 1;
        public static final int ITPMS_WARN_NOWARN_VALUE = 0;
        public static final int ITPMS_WARN_SYSFAILR_VALUE = 7;
        public static final int ITPMS_WARN_SYSUNAVI_VALUE = 6;
        public static final int ITPMS_WARN_WARNFL_VALUE = 2;
        public static final int ITPMS_WARN_WARNFR_VALUE = 3;
        public static final int ITPMS_WARN_WARNRL_VALUE = 4;
        public static final int ITPMS_WARN_WARNRR_VALUE = 5;
        private static final Internal.EnumLiteMap<iTPMSWarning> internalValueMap = new Internal.EnumLiteMap<iTPMSWarning>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.iTPMSWarning.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public iTPMSWarning findValueByNumber(int number) {
                return iTPMSWarning.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static iTPMSWarning valueOf(int value) {
            return forNumber(value);
        }

        public static iTPMSWarning forNumber(int value) {
            switch (value) {
                case 0:
                    return ITPMS_WARN_NOWARN;
                case 1:
                    return ITPMS_WARN_CMNWARN;
                case 2:
                    return ITPMS_WARN_WARNFL;
                case 3:
                    return ITPMS_WARN_WARNFR;
                case 4:
                    return ITPMS_WARN_WARNRL;
                case 5:
                    return ITPMS_WARN_WARNRR;
                case 6:
                    return ITPMS_WARN_SYSUNAVI;
                case 7:
                    return ITPMS_WARN_SYSFAILR;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<iTPMSWarning> internalGetValueMap() {
            return internalValueMap;
        }

        iTPMSWarning(int value) {
            this.value = value;
        }
    }

    public enum PowerFlowValues implements Internal.EnumLite {
        PF_NOT_READY(0),
        PF_MAIN_CHARG(1),
        PF_BOOST(2),
        PF_EAWD(3),
        PF_ENGINE_ONLY(4),
        PF_ENGINE_ONLY_AND_CHARGE(5),
        PF_ELECTRIC_DRIVE(6),
        PF_STANDSTILL_ENGINE_OFF(7),
        PF_STANDSTILL_ENGINE_ON(8),
        PF_STANDSTILL_ENGINE_ON_CHARGE(9),
        PF_ENGINE_OFF_REGEN_BRAKE(10),
        PF_ENGINE_ON_REGEN_BRAKE(11),
        PF_ENGINE_ON_REGEN_BRAKE_CHARGE(12);

        public static final int PF_BOOST_VALUE = 2;
        public static final int PF_EAWD_VALUE = 3;
        public static final int PF_ELECTRIC_DRIVE_VALUE = 6;
        public static final int PF_ENGINE_OFF_REGEN_BRAKE_VALUE = 10;
        public static final int PF_ENGINE_ONLY_AND_CHARGE_VALUE = 5;
        public static final int PF_ENGINE_ONLY_VALUE = 4;
        public static final int PF_ENGINE_ON_REGEN_BRAKE_CHARGE_VALUE = 12;
        public static final int PF_ENGINE_ON_REGEN_BRAKE_VALUE = 11;
        public static final int PF_MAIN_CHARG_VALUE = 1;
        public static final int PF_NOT_READY_VALUE = 0;
        public static final int PF_STANDSTILL_ENGINE_OFF_VALUE = 7;
        public static final int PF_STANDSTILL_ENGINE_ON_CHARGE_VALUE = 9;
        public static final int PF_STANDSTILL_ENGINE_ON_VALUE = 8;
        private static final Internal.EnumLiteMap<PowerFlowValues> internalValueMap = new Internal.EnumLiteMap<PowerFlowValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PowerFlowValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PowerFlowValues findValueByNumber(int number) {
                return PowerFlowValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static PowerFlowValues valueOf(int value) {
            return forNumber(value);
        }

        public static PowerFlowValues forNumber(int value) {
            switch (value) {
                case 0:
                    return PF_NOT_READY;
                case 1:
                    return PF_MAIN_CHARG;
                case 2:
                    return PF_BOOST;
                case 3:
                    return PF_EAWD;
                case 4:
                    return PF_ENGINE_ONLY;
                case 5:
                    return PF_ENGINE_ONLY_AND_CHARGE;
                case 6:
                    return PF_ELECTRIC_DRIVE;
                case 7:
                    return PF_STANDSTILL_ENGINE_OFF;
                case 8:
                    return PF_STANDSTILL_ENGINE_ON;
                case 9:
                    return PF_STANDSTILL_ENGINE_ON_CHARGE;
                case 10:
                    return PF_ENGINE_OFF_REGEN_BRAKE;
                case 11:
                    return PF_ENGINE_ON_REGEN_BRAKE;
                case 12:
                    return PF_ENGINE_ON_REGEN_BRAKE_CHARGE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<PowerFlowValues> internalGetValueMap() {
            return internalValueMap;
        }

        PowerFlowValues(int value) {
            this.value = value;
        }
    }

    public enum dTPMSUnitValues implements Internal.EnumLite {
        DTPMS_UNIT_KPA(0),
        DTPMS_UNIT_PSI(1),
        DTPMS_UNIT_BAR(2);

        public static final int DTPMS_UNIT_BAR_VALUE = 2;
        public static final int DTPMS_UNIT_KPA_VALUE = 0;
        public static final int DTPMS_UNIT_PSI_VALUE = 1;
        private static final Internal.EnumLiteMap<dTPMSUnitValues> internalValueMap = new Internal.EnumLiteMap<dTPMSUnitValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.dTPMSUnitValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public dTPMSUnitValues findValueByNumber(int number) {
                return dTPMSUnitValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static dTPMSUnitValues valueOf(int value) {
            return forNumber(value);
        }

        public static dTPMSUnitValues forNumber(int value) {
            switch (value) {
                case 0:
                    return DTPMS_UNIT_KPA;
                case 1:
                    return DTPMS_UNIT_PSI;
                case 2:
                    return DTPMS_UNIT_BAR;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<dTPMSUnitValues> internalGetValueMap() {
            return internalValueMap;
        }

        dTPMSUnitValues(int value) {
            this.value = value;
        }
    }

    public enum dTPMSWarnLevelValues implements Internal.EnumLite {
        DTPMS_WARN_NOWARN(0),
        DTPMS_WARN_SOFTWARN(1),
        DTPMS_WARN_HARDWARN(2),
        DTPMS_WARN_SNSRFLT(3);

        public static final int DTPMS_WARN_HARDWARN_VALUE = 2;
        public static final int DTPMS_WARN_NOWARN_VALUE = 0;
        public static final int DTPMS_WARN_SNSRFLT_VALUE = 3;
        public static final int DTPMS_WARN_SOFTWARN_VALUE = 1;
        private static final Internal.EnumLiteMap<dTPMSWarnLevelValues> internalValueMap = new Internal.EnumLiteMap<dTPMSWarnLevelValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.dTPMSWarnLevelValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public dTPMSWarnLevelValues findValueByNumber(int number) {
                return dTPMSWarnLevelValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static dTPMSWarnLevelValues valueOf(int value) {
            return forNumber(value);
        }

        public static dTPMSWarnLevelValues forNumber(int value) {
            switch (value) {
                case 0:
                    return DTPMS_WARN_NOWARN;
                case 1:
                    return DTPMS_WARN_SOFTWARN;
                case 2:
                    return DTPMS_WARN_HARDWARN;
                case 3:
                    return DTPMS_WARN_SNSRFLT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<dTPMSWarnLevelValues> internalGetValueMap() {
            return internalValueMap;
        }

        dTPMSWarnLevelValues(int value) {
            this.value = value;
        }
    }

    public enum AMBSaveColorValues implements Internal.EnumLite {
        AMB_SAVECOL_SAVE(0),
        AMB_SAVECOL_DELETE(1);

        public static final int AMB_SAVECOL_DELETE_VALUE = 1;
        public static final int AMB_SAVECOL_SAVE_VALUE = 0;
        private static final Internal.EnumLiteMap<AMBSaveColorValues> internalValueMap = new Internal.EnumLiteMap<AMBSaveColorValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.AMBSaveColorValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AMBSaveColorValues findValueByNumber(int number) {
                return AMBSaveColorValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static AMBSaveColorValues valueOf(int value) {
            return forNumber(value);
        }

        public static AMBSaveColorValues forNumber(int value) {
            switch (value) {
                case 0:
                    return AMB_SAVECOL_SAVE;
                case 1:
                    return AMB_SAVECOL_DELETE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<AMBSaveColorValues> internalGetValueMap() {
            return internalValueMap;
        }

        AMBSaveColorValues(int value) {
            this.value = value;
        }
    }

    public enum FanModeValues implements Internal.EnumLite {
        FANMODE_FLR(0),
        FANMODE_VENT(1),
        FANMODE_DEFRST(2),
        FANMODE_FLR_DEFRST(3),
        FANMODE_FLR_VENT(4),
        FANMODE_VENT_DEFRST(5),
        FANMODE_FLR_VENT_DEFRST(6),
        FANMODE_AUT(7);

        public static final int FANMODE_AUT_VALUE = 7;
        public static final int FANMODE_DEFRST_VALUE = 2;
        public static final int FANMODE_FLR_DEFRST_VALUE = 3;
        public static final int FANMODE_FLR_VALUE = 0;
        public static final int FANMODE_FLR_VENT_DEFRST_VALUE = 6;
        public static final int FANMODE_FLR_VENT_VALUE = 4;
        public static final int FANMODE_VENT_DEFRST_VALUE = 5;
        public static final int FANMODE_VENT_VALUE = 1;
        private static final Internal.EnumLiteMap<FanModeValues> internalValueMap = new Internal.EnumLiteMap<FanModeValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.FanModeValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public FanModeValues findValueByNumber(int number) {
                return FanModeValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static FanModeValues valueOf(int value) {
            return forNumber(value);
        }

        public static FanModeValues forNumber(int value) {
            switch (value) {
                case 0:
                    return FANMODE_FLR;
                case 1:
                    return FANMODE_VENT;
                case 2:
                    return FANMODE_DEFRST;
                case 3:
                    return FANMODE_FLR_DEFRST;
                case 4:
                    return FANMODE_FLR_VENT;
                case 5:
                    return FANMODE_VENT_DEFRST;
                case 6:
                    return FANMODE_FLR_VENT_DEFRST;
                case 7:
                    return FANMODE_AUT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<FanModeValues> internalGetValueMap() {
            return internalValueMap;
        }

        FanModeValues(int value) {
            this.value = value;
        }
    }

    public enum FanLevelValues implements Internal.EnumLite {
        FANLEVEL_OFF(0),
        FANLEVEL_1(1),
        FANLEVEL_2(2),
        FANLEVEL_3(3),
        FANLEVEL_4(4),
        FANLEVEL_5(5),
        FANLEVEL_6(6),
        FANLEVEL_MAX(7),
        FANLEVEL_AUT(8);

        public static final int FANLEVEL_1_VALUE = 1;
        public static final int FANLEVEL_2_VALUE = 2;
        public static final int FANLEVEL_3_VALUE = 3;
        public static final int FANLEVEL_4_VALUE = 4;
        public static final int FANLEVEL_5_VALUE = 5;
        public static final int FANLEVEL_6_VALUE = 6;
        public static final int FANLEVEL_AUT_VALUE = 8;
        public static final int FANLEVEL_MAX_VALUE = 7;
        public static final int FANLEVEL_OFF_VALUE = 0;
        private static final Internal.EnumLiteMap<FanLevelValues> internalValueMap = new Internal.EnumLiteMap<FanLevelValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.FanLevelValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public FanLevelValues findValueByNumber(int number) {
                return FanLevelValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static FanLevelValues valueOf(int value) {
            return forNumber(value);
        }

        public static FanLevelValues forNumber(int value) {
            switch (value) {
                case 0:
                    return FANLEVEL_OFF;
                case 1:
                    return FANLEVEL_1;
                case 2:
                    return FANLEVEL_2;
                case 3:
                    return FANLEVEL_3;
                case 4:
                    return FANLEVEL_4;
                case 5:
                    return FANLEVEL_5;
                case 6:
                    return FANLEVEL_6;
                case 7:
                    return FANLEVEL_MAX;
                case 8:
                    return FANLEVEL_AUT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<FanLevelValues> internalGetValueMap() {
            return internalValueMap;
        }

        FanLevelValues(int value) {
            this.value = value;
        }
    }

    public enum AutoSettingValues implements Internal.EnumLite {
        AUTOSETTING_SILENT(0),
        AUTOSETTING_NORMAL(1),
        AUTOSETTING_HIGH(2);

        public static final int AUTOSETTING_HIGH_VALUE = 2;
        public static final int AUTOSETTING_NORMAL_VALUE = 1;
        public static final int AUTOSETTING_SILENT_VALUE = 0;
        private static final Internal.EnumLiteMap<AutoSettingValues> internalValueMap = new Internal.EnumLiteMap<AutoSettingValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.AutoSettingValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AutoSettingValues findValueByNumber(int number) {
                return AutoSettingValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static AutoSettingValues valueOf(int value) {
            return forNumber(value);
        }

        public static AutoSettingValues forNumber(int value) {
            switch (value) {
                case 0:
                    return AUTOSETTING_SILENT;
                case 1:
                    return AUTOSETTING_NORMAL;
                case 2:
                    return AUTOSETTING_HIGH;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<AutoSettingValues> internalGetValueMap() {
            return internalValueMap;
        }

        AutoSettingValues(int value) {
            this.value = value;
        }
    }

    public enum DefrostValues implements Internal.EnumLite {
        DEFROST_OFF(0),
        DEFROST_ON(1),
        DEFROST_AUTO(2);

        public static final int DEFROST_AUTO_VALUE = 2;
        public static final int DEFROST_OFF_VALUE = 0;
        public static final int DEFROST_ON_VALUE = 1;
        private static final Internal.EnumLiteMap<DefrostValues> internalValueMap = new Internal.EnumLiteMap<DefrostValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.DefrostValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DefrostValues findValueByNumber(int number) {
                return DefrostValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static DefrostValues valueOf(int value) {
            return forNumber(value);
        }

        public static DefrostValues forNumber(int value) {
            switch (value) {
                case 0:
                    return DEFROST_OFF;
                case 1:
                    return DEFROST_ON;
                case 2:
                    return DEFROST_AUTO;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DefrostValues> internalGetValueMap() {
            return internalValueMap;
        }

        DefrostValues(int value) {
            this.value = value;
        }
    }

    public enum VariantValues implements Internal.EnumLite {
        VARIANT_MCC(0),
        VARIANT_ECC(1);

        public static final int VARIANT_ECC_VALUE = 1;
        public static final int VARIANT_MCC_VALUE = 0;
        private static final Internal.EnumLiteMap<VariantValues> internalValueMap = new Internal.EnumLiteMap<VariantValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.VariantValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public VariantValues findValueByNumber(int number) {
                return VariantValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static VariantValues valueOf(int value) {
            return forNumber(value);
        }

        public static VariantValues forNumber(int value) {
            switch (value) {
                case 0:
                    return VARIANT_MCC;
                case 1:
                    return VARIANT_ECC;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<VariantValues> internalGetValueMap() {
            return internalValueMap;
        }

        VariantValues(int value) {
            this.value = value;
        }
    }

    public enum VentnSideValues implements Internal.EnumLite {
        VENTNSIDE_LEFT(0),
        VENTNSIDE_RIGHT(1);

        public static final int VENTNSIDE_LEFT_VALUE = 0;
        public static final int VENTNSIDE_RIGHT_VALUE = 1;
        private static final Internal.EnumLiteMap<VentnSideValues> internalValueMap = new Internal.EnumLiteMap<VentnSideValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.VentnSideValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public VentnSideValues findValueByNumber(int number) {
                return VentnSideValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static VentnSideValues valueOf(int value) {
            return forNumber(value);
        }

        public static VentnSideValues forNumber(int value) {
            switch (value) {
                case 0:
                    return VENTNSIDE_LEFT;
                case 1:
                    return VENTNSIDE_RIGHT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<VentnSideValues> internalGetValueMap() {
            return internalValueMap;
        }

        VentnSideValues(int value) {
            this.value = value;
        }
    }

    public enum SeatLevelValues implements Internal.EnumLite {
        SEAT_LEVEL_OFF(0),
        SEAT_LEVEL_LVL1(1),
        SEAT_LEVEL_LVL2(2),
        SEAT_LEVEL_LVL3(3);

        public static final int SEAT_LEVEL_LVL1_VALUE = 1;
        public static final int SEAT_LEVEL_LVL2_VALUE = 2;
        public static final int SEAT_LEVEL_LVL3_VALUE = 3;
        public static final int SEAT_LEVEL_OFF_VALUE = 0;
        private static final Internal.EnumLiteMap<SeatLevelValues> internalValueMap = new Internal.EnumLiteMap<SeatLevelValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.SeatLevelValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SeatLevelValues findValueByNumber(int number) {
                return SeatLevelValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static SeatLevelValues valueOf(int value) {
            return forNumber(value);
        }

        public static SeatLevelValues forNumber(int value) {
            switch (value) {
                case 0:
                    return SEAT_LEVEL_OFF;
                case 1:
                    return SEAT_LEVEL_LVL1;
                case 2:
                    return SEAT_LEVEL_LVL2;
                case 3:
                    return SEAT_LEVEL_LVL3;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SeatLevelValues> internalGetValueMap() {
            return internalValueMap;
        }

        SeatLevelValues(int value) {
            this.value = value;
        }
    }

    public enum SeatAutoLevelValues implements Internal.EnumLite {
        SEAT_AUTOLEVEL_OFF(0),
        SEAT_AUTOLEVEL_LVL1(1),
        SEAT_AUTOLEVEL_LVL2(2),
        SEAT_AUTOLEVEL_LVL3(3);

        public static final int SEAT_AUTOLEVEL_LVL1_VALUE = 1;
        public static final int SEAT_AUTOLEVEL_LVL2_VALUE = 2;
        public static final int SEAT_AUTOLEVEL_LVL3_VALUE = 3;
        public static final int SEAT_AUTOLEVEL_OFF_VALUE = 0;
        private static final Internal.EnumLiteMap<SeatAutoLevelValues> internalValueMap = new Internal.EnumLiteMap<SeatAutoLevelValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.SeatAutoLevelValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SeatAutoLevelValues findValueByNumber(int number) {
                return SeatAutoLevelValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static SeatAutoLevelValues valueOf(int value) {
            return forNumber(value);
        }

        public static SeatAutoLevelValues forNumber(int value) {
            switch (value) {
                case 0:
                    return SEAT_AUTOLEVEL_OFF;
                case 1:
                    return SEAT_AUTOLEVEL_LVL1;
                case 2:
                    return SEAT_AUTOLEVEL_LVL2;
                case 3:
                    return SEAT_AUTOLEVEL_LVL3;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SeatAutoLevelValues> internalGetValueMap() {
            return internalValueMap;
        }

        SeatAutoLevelValues(int value) {
            this.value = value;
        }
    }

    public enum SeatTimerValues implements Internal.EnumLite {
        SEAT_TIMER_OFF(0),
        SEAT_TIMER_1(1),
        SEAT_TIMER_2(2),
        SEAT_TIMER_3(3);

        public static final int SEAT_TIMER_1_VALUE = 1;
        public static final int SEAT_TIMER_2_VALUE = 2;
        public static final int SEAT_TIMER_3_VALUE = 3;
        public static final int SEAT_TIMER_OFF_VALUE = 0;
        private static final Internal.EnumLiteMap<SeatTimerValues> internalValueMap = new Internal.EnumLiteMap<SeatTimerValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.SeatTimerValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SeatTimerValues findValueByNumber(int number) {
                return SeatTimerValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static SeatTimerValues valueOf(int value) {
            return forNumber(value);
        }

        public static SeatTimerValues forNumber(int value) {
            switch (value) {
                case 0:
                    return SEAT_TIMER_OFF;
                case 1:
                    return SEAT_TIMER_1;
                case 2:
                    return SEAT_TIMER_2;
                case 3:
                    return SEAT_TIMER_3;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SeatTimerValues> internalGetValueMap() {
            return internalValueMap;
        }

        SeatTimerValues(int value) {
            this.value = value;
        }
    }

    public enum RotaryRiValues implements Internal.EnumLite {
        ROTARYRI_FAN(0),
        ROTARYRI_TEMP(1);

        public static final int ROTARYRI_FAN_VALUE = 0;
        public static final int ROTARYRI_TEMP_VALUE = 1;
        private static final Internal.EnumLiteMap<RotaryRiValues> internalValueMap = new Internal.EnumLiteMap<RotaryRiValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.RotaryRiValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public RotaryRiValues findValueByNumber(int number) {
                return RotaryRiValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static RotaryRiValues valueOf(int value) {
            return forNumber(value);
        }

        public static RotaryRiValues forNumber(int value) {
            switch (value) {
                case 0:
                    return ROTARYRI_FAN;
                case 1:
                    return ROTARYRI_TEMP;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<RotaryRiValues> internalGetValueMap() {
            return internalValueMap;
        }

        RotaryRiValues(int value) {
            this.value = value;
        }
    }

    public enum ButtonStatus implements Internal.EnumLite {
        BUTTON_IDLE(0),
        BUTTON_PUSHED(1);

        public static final int BUTTON_IDLE_VALUE = 0;
        public static final int BUTTON_PUSHED_VALUE = 1;
        private static final Internal.EnumLiteMap<ButtonStatus> internalValueMap = new Internal.EnumLiteMap<ButtonStatus>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.ButtonStatus.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ButtonStatus findValueByNumber(int number) {
                return ButtonStatus.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static ButtonStatus valueOf(int value) {
            return forNumber(value);
        }

        public static ButtonStatus forNumber(int value) {
            switch (value) {
                case 0:
                    return BUTTON_IDLE;
                case 1:
                    return BUTTON_PUSHED;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<ButtonStatus> internalGetValueMap() {
            return internalValueMap;
        }

        ButtonStatus(int value) {
            this.value = value;
        }
    }

    public enum KnobStatus implements Internal.EnumLite {
        KNOB_IDLE(0),
        KNOB_INCREASED(1),
        KNOB_DECREASED(2);

        public static final int KNOB_DECREASED_VALUE = 2;
        public static final int KNOB_IDLE_VALUE = 0;
        public static final int KNOB_INCREASED_VALUE = 1;
        private static final Internal.EnumLiteMap<KnobStatus> internalValueMap = new Internal.EnumLiteMap<KnobStatus>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.KnobStatus.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public KnobStatus findValueByNumber(int number) {
                return KnobStatus.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static KnobStatus valueOf(int value) {
            return forNumber(value);
        }

        public static KnobStatus forNumber(int value) {
            switch (value) {
                case 0:
                    return KNOB_IDLE;
                case 1:
                    return KNOB_INCREASED;
                case 2:
                    return KNOB_DECREASED;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<KnobStatus> internalGetValueMap() {
            return internalValueMap;
        }

        KnobStatus(int value) {
            this.value = value;
        }
    }

    public enum TemperatureFormat implements Internal.EnumLite {
        TEMPERATURE_CELSIUS(0),
        TEMPERATURE_FAHRENHEIT(1);

        public static final int TEMPERATURE_CELSIUS_VALUE = 0;
        public static final int TEMPERATURE_FAHRENHEIT_VALUE = 1;
        private static final Internal.EnumLiteMap<TemperatureFormat> internalValueMap = new Internal.EnumLiteMap<TemperatureFormat>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.TemperatureFormat.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public TemperatureFormat findValueByNumber(int number) {
                return TemperatureFormat.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static TemperatureFormat valueOf(int value) {
            return forNumber(value);
        }

        public static TemperatureFormat forNumber(int value) {
            switch (value) {
                case 0:
                    return TEMPERATURE_CELSIUS;
                case 1:
                    return TEMPERATURE_FAHRENHEIT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<TemperatureFormat> internalGetValueMap() {
            return internalValueMap;
        }

        TemperatureFormat(int value) {
            this.value = value;
        }
    }

    public enum LCWVolumeValues implements Internal.EnumLite {
        LCW_VOL_OFF(0),
        LCW_VOL_LOW(1),
        LCW_VOL_MID(2),
        LCW_VOL_HIGH(3);

        public static final int LCW_VOL_HIGH_VALUE = 3;
        public static final int LCW_VOL_LOW_VALUE = 1;
        public static final int LCW_VOL_MID_VALUE = 2;
        public static final int LCW_VOL_OFF_VALUE = 0;
        private static final Internal.EnumLiteMap<LCWVolumeValues> internalValueMap = new Internal.EnumLiteMap<LCWVolumeValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.LCWVolumeValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public LCWVolumeValues findValueByNumber(int number) {
                return LCWVolumeValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static LCWVolumeValues valueOf(int value) {
            return forNumber(value);
        }

        public static LCWVolumeValues forNumber(int value) {
            switch (value) {
                case 0:
                    return LCW_VOL_OFF;
                case 1:
                    return LCW_VOL_LOW;
                case 2:
                    return LCW_VOL_MID;
                case 3:
                    return LCW_VOL_HIGH;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<LCWVolumeValues> internalGetValueMap() {
            return internalValueMap;
        }

        LCWVolumeValues(int value) {
            this.value = value;
        }
    }

    public enum DOWVolumeValues implements Internal.EnumLite {
        DOW_VOL_OFF(0),
        DOW_VOL_LOW(1),
        DOW_VOL_MID(2),
        DOW_VOL_HIGH(3);

        public static final int DOW_VOL_HIGH_VALUE = 3;
        public static final int DOW_VOL_LOW_VALUE = 1;
        public static final int DOW_VOL_MID_VALUE = 2;
        public static final int DOW_VOL_OFF_VALUE = 0;
        private static final Internal.EnumLiteMap<DOWVolumeValues> internalValueMap = new Internal.EnumLiteMap<DOWVolumeValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.DOWVolumeValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DOWVolumeValues findValueByNumber(int number) {
                return DOWVolumeValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static DOWVolumeValues valueOf(int value) {
            return forNumber(value);
        }

        public static DOWVolumeValues forNumber(int value) {
            switch (value) {
                case 0:
                    return DOW_VOL_OFF;
                case 1:
                    return DOW_VOL_LOW;
                case 2:
                    return DOW_VOL_MID;
                case 3:
                    return DOW_VOL_HIGH;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DOWVolumeValues> internalGetValueMap() {
            return internalValueMap;
        }

        DOWVolumeValues(int value) {
            this.value = value;
        }
    }

    public enum PACCameraTypeValues implements Internal.EnumLite {
        PAC_CAMERATYPE_NONE(0),
        PAC_CAMERATYPE_REARONLY(1),
        PAC_CAMERATYPE_360CAM(2);

        public static final int PAC_CAMERATYPE_360CAM_VALUE = 2;
        public static final int PAC_CAMERATYPE_NONE_VALUE = 0;
        public static final int PAC_CAMERATYPE_REARONLY_VALUE = 1;
        private static final Internal.EnumLiteMap<PACCameraTypeValues> internalValueMap = new Internal.EnumLiteMap<PACCameraTypeValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PACCameraTypeValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PACCameraTypeValues findValueByNumber(int number) {
                return PACCameraTypeValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static PACCameraTypeValues valueOf(int value) {
            return forNumber(value);
        }

        public static PACCameraTypeValues forNumber(int value) {
            switch (value) {
                case 0:
                    return PAC_CAMERATYPE_NONE;
                case 1:
                    return PAC_CAMERATYPE_REARONLY;
                case 2:
                    return PAC_CAMERATYPE_360CAM;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<PACCameraTypeValues> internalGetValueMap() {
            return internalValueMap;
        }

        PACCameraTypeValues(int value) {
            this.value = value;
        }
    }

    public enum PACPaViewSelectionValues implements Internal.EnumLite {
        PAC_PA_VIEWSELECTION_OFF(0),
        PAC_PA_VIEWSELECTION_FRONT(1),
        PAC_PA_VIEWSELECTION_TOPPLANAR(2),
        PAC_PA_VIEWSELECTION_REAR(3),
        PAC_PA_VIEWSELECTION_DOUBLESIDE(4),
        PAC_PA_VIEWSELECTION_3DVIEW(5),
        PAC_PA_VIEWSELECTION_REARLEFT3D(6),
        PAC_PA_VIEWSELECTION_REARRIGHT3D(7);

        public static final int PAC_PA_VIEWSELECTION_3DVIEW_VALUE = 5;
        public static final int PAC_PA_VIEWSELECTION_DOUBLESIDE_VALUE = 4;
        public static final int PAC_PA_VIEWSELECTION_FRONT_VALUE = 1;
        public static final int PAC_PA_VIEWSELECTION_OFF_VALUE = 0;
        public static final int PAC_PA_VIEWSELECTION_REARLEFT3D_VALUE = 6;
        public static final int PAC_PA_VIEWSELECTION_REARRIGHT3D_VALUE = 7;
        public static final int PAC_PA_VIEWSELECTION_REAR_VALUE = 3;
        public static final int PAC_PA_VIEWSELECTION_TOPPLANAR_VALUE = 2;
        private static final Internal.EnumLiteMap<PACPaViewSelectionValues> internalValueMap = new Internal.EnumLiteMap<PACPaViewSelectionValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PACPaViewSelectionValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PACPaViewSelectionValues findValueByNumber(int number) {
                return PACPaViewSelectionValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static PACPaViewSelectionValues valueOf(int value) {
            return forNumber(value);
        }

        public static PACPaViewSelectionValues forNumber(int value) {
            switch (value) {
                case 0:
                    return PAC_PA_VIEWSELECTION_OFF;
                case 1:
                    return PAC_PA_VIEWSELECTION_FRONT;
                case 2:
                    return PAC_PA_VIEWSELECTION_TOPPLANAR;
                case 3:
                    return PAC_PA_VIEWSELECTION_REAR;
                case 4:
                    return PAC_PA_VIEWSELECTION_DOUBLESIDE;
                case 5:
                    return PAC_PA_VIEWSELECTION_3DVIEW;
                case 6:
                    return PAC_PA_VIEWSELECTION_REARLEFT3D;
                case 7:
                    return PAC_PA_VIEWSELECTION_REARRIGHT3D;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<PACPaViewSelectionValues> internalGetValueMap() {
            return internalValueMap;
        }

        PACPaViewSelectionValues(int value) {
            this.value = value;
        }
    }

    public enum PASSoundValues implements Internal.EnumLite {
        PAS_SOUND_LEVEL1(0),
        PAS_SOUND_LEVEL2(1),
        PAS_SOUND_LEVEL3(2),
        PAS_SOUND_NOWARN(3);

        public static final int PAS_SOUND_LEVEL1_VALUE = 0;
        public static final int PAS_SOUND_LEVEL2_VALUE = 1;
        public static final int PAS_SOUND_LEVEL3_VALUE = 2;
        public static final int PAS_SOUND_NOWARN_VALUE = 3;
        private static final Internal.EnumLiteMap<PASSoundValues> internalValueMap = new Internal.EnumLiteMap<PASSoundValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PASSoundValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PASSoundValues findValueByNumber(int number) {
                return PASSoundValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static PASSoundValues valueOf(int value) {
            return forNumber(value);
        }

        public static PASSoundValues forNumber(int value) {
            switch (value) {
                case 0:
                    return PAS_SOUND_LEVEL1;
                case 1:
                    return PAS_SOUND_LEVEL2;
                case 2:
                    return PAS_SOUND_LEVEL3;
                case 3:
                    return PAS_SOUND_NOWARN;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<PASSoundValues> internalGetValueMap() {
            return internalValueMap;
        }

        PASSoundValues(int value) {
            this.value = value;
        }
    }

    public enum PASTypeValues implements Internal.EnumLite {
        PAS_TYPE_SENSOR_NONE(0),
        PAS_TYPE_SENSOR_REAR(1),
        PAS_TYPE_SENSOR_FRONTREAR(2),
        PAS_TYPE_SENSOR_SIDEFRONTREAR(3);

        public static final int PAS_TYPE_SENSOR_FRONTREAR_VALUE = 2;
        public static final int PAS_TYPE_SENSOR_NONE_VALUE = 0;
        public static final int PAS_TYPE_SENSOR_REAR_VALUE = 1;
        public static final int PAS_TYPE_SENSOR_SIDEFRONTREAR_VALUE = 3;
        private static final Internal.EnumLiteMap<PASTypeValues> internalValueMap = new Internal.EnumLiteMap<PASTypeValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PASTypeValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PASTypeValues findValueByNumber(int number) {
                return PASTypeValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static PASTypeValues valueOf(int value) {
            return forNumber(value);
        }

        public static PASTypeValues forNumber(int value) {
            switch (value) {
                case 0:
                    return PAS_TYPE_SENSOR_NONE;
                case 1:
                    return PAS_TYPE_SENSOR_REAR;
                case 2:
                    return PAS_TYPE_SENSOR_FRONTREAR;
                case 3:
                    return PAS_TYPE_SENSOR_SIDEFRONTREAR;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<PASTypeValues> internalGetValueMap() {
            return internalValueMap;
        }

        PASTypeValues(int value) {
            this.value = value;
        }
    }

    public enum PASVolumeSettingValues implements Internal.EnumLite {
        PAS_VOLUMESETTING_LOW(0),
        PAS_VOLUMESETTING_MID(1),
        PAS_VOLUMESETTING_HIGH(2);

        public static final int PAS_VOLUMESETTING_HIGH_VALUE = 2;
        public static final int PAS_VOLUMESETTING_LOW_VALUE = 0;
        public static final int PAS_VOLUMESETTING_MID_VALUE = 1;
        private static final Internal.EnumLiteMap<PASVolumeSettingValues> internalValueMap = new Internal.EnumLiteMap<PASVolumeSettingValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PASVolumeSettingValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PASVolumeSettingValues findValueByNumber(int number) {
                return PASVolumeSettingValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static PASVolumeSettingValues valueOf(int value) {
            return forNumber(value);
        }

        public static PASVolumeSettingValues forNumber(int value) {
            switch (value) {
                case 0:
                    return PAS_VOLUMESETTING_LOW;
                case 1:
                    return PAS_VOLUMESETTING_MID;
                case 2:
                    return PAS_VOLUMESETTING_HIGH;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<PASVolumeSettingValues> internalGetValueMap() {
            return internalValueMap;
        }

        PASVolumeSettingValues(int value) {
            this.value = value;
        }
    }

    public enum PASDistanceStatusValues implements Internal.EnumLite {
        PAS_DISTANCESTATUS_NOVALIDDISTANCE(0),
        PAS_DISTANCESTATUS_VALIDDISTANCE(1);

        public static final int PAS_DISTANCESTATUS_NOVALIDDISTANCE_VALUE = 0;
        public static final int PAS_DISTANCESTATUS_VALIDDISTANCE_VALUE = 1;
        private static final Internal.EnumLiteMap<PASDistanceStatusValues> internalValueMap = new Internal.EnumLiteMap<PASDistanceStatusValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PASDistanceStatusValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PASDistanceStatusValues findValueByNumber(int number) {
                return PASDistanceStatusValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static PASDistanceStatusValues valueOf(int value) {
            return forNumber(value);
        }

        public static PASDistanceStatusValues forNumber(int value) {
            switch (value) {
                case 0:
                    return PAS_DISTANCESTATUS_NOVALIDDISTANCE;
                case 1:
                    return PAS_DISTANCESTATUS_VALIDDISTANCE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<PASDistanceStatusValues> internalGetValueMap() {
            return internalValueMap;
        }

        PASDistanceStatusValues(int value) {
            this.value = value;
        }
    }

    public enum SAPPaParkInTypeValues implements Internal.EnumLite {
        SAP_PA_PARKINTYPE_PARAPERP(0),
        SAP_PA_PARKINTYPE_PERP(1),
        SAP_PA_PARKINTYPE_RARA(2);

        public static final int SAP_PA_PARKINTYPE_PARAPERP_VALUE = 0;
        public static final int SAP_PA_PARKINTYPE_PERP_VALUE = 1;
        public static final int SAP_PA_PARKINTYPE_RARA_VALUE = 2;
        private static final Internal.EnumLiteMap<SAPPaParkInTypeValues> internalValueMap = new Internal.EnumLiteMap<SAPPaParkInTypeValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.SAPPaParkInTypeValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SAPPaParkInTypeValues findValueByNumber(int number) {
                return SAPPaParkInTypeValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static SAPPaParkInTypeValues valueOf(int value) {
            return forNumber(value);
        }

        public static SAPPaParkInTypeValues forNumber(int value) {
            switch (value) {
                case 0:
                    return SAP_PA_PARKINTYPE_PARAPERP;
                case 1:
                    return SAP_PA_PARKINTYPE_PERP;
                case 2:
                    return SAP_PA_PARKINTYPE_RARA;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SAPPaParkInTypeValues> internalGetValueMap() {
            return internalValueMap;
        }

        SAPPaParkInTypeValues(int value) {
            this.value = value;
        }
    }

    public enum SAPParkInTypeRecValues implements Internal.EnumLite {
        SAP_PARKINTYPEREC_PARA(0),
        SAP_PARKINTYPEREC_PERP(1);

        public static final int SAP_PARKINTYPEREC_PARA_VALUE = 0;
        public static final int SAP_PARKINTYPEREC_PERP_VALUE = 1;
        private static final Internal.EnumLiteMap<SAPParkInTypeRecValues> internalValueMap = new Internal.EnumLiteMap<SAPParkInTypeRecValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.SAPParkInTypeRecValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SAPParkInTypeRecValues findValueByNumber(int number) {
                return SAPParkInTypeRecValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static SAPParkInTypeRecValues valueOf(int value) {
            return forNumber(value);
        }

        public static SAPParkInTypeRecValues forNumber(int value) {
            switch (value) {
                case 0:
                    return SAP_PARKINTYPEREC_PARA;
                case 1:
                    return SAP_PARKINTYPEREC_PERP;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SAPParkInTypeRecValues> internalGetValueMap() {
            return internalValueMap;
        }

        SAPParkInTypeRecValues(int value) {
            this.value = value;
        }
    }

    public enum SAPScanningValues implements Internal.EnumLite {
        SAP_SCANNING_SCANRIGHT(0),
        SAP_SCANNING_SCANLEFT(1),
        SAP_SCANNING_NOSCAN(2);

        public static final int SAP_SCANNING_NOSCAN_VALUE = 2;
        public static final int SAP_SCANNING_SCANLEFT_VALUE = 1;
        public static final int SAP_SCANNING_SCANRIGHT_VALUE = 0;
        private static final Internal.EnumLiteMap<SAPScanningValues> internalValueMap = new Internal.EnumLiteMap<SAPScanningValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.SAPScanningValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SAPScanningValues findValueByNumber(int number) {
                return SAPScanningValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static SAPScanningValues valueOf(int value) {
            return forNumber(value);
        }

        public static SAPScanningValues forNumber(int value) {
            switch (value) {
                case 0:
                    return SAP_SCANNING_SCANRIGHT;
                case 1:
                    return SAP_SCANNING_SCANLEFT;
                case 2:
                    return SAP_SCANNING_NOSCAN;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SAPScanningValues> internalGetValueMap() {
            return internalValueMap;
        }

        SAPScanningValues(int value) {
            this.value = value;
        }
    }

    public enum SAPParkInNotificationValues implements Internal.EnumLite {
        SAP_PARKINNOTI_INSCANRIGHT(0),
        SAP_PARKINNOTI_INSCANLEFT(1),
        SAP_PARKINNOTI_INSLOTFOUNDCONFWD(2),
        SAP_PARKINNOTI_INOVERSPEEDSCAN(3),
        SAP_PARKINNOTI_INPARKFOUNDSTOP(4),
        SAP_PARKINNOTI_INPUTREVGEAR(5),
        SAP_PARKINNOTI_INPUTREVGEARAGAIN(6),
        SAP_PARKINNOTI_INLOOKAROUNDLEFT(7),
        SAP_PARKINNOTI_INLOOKAROUNDRIGHT(8),
        SAP_PARKINNOTI_INFIRSTREVSLOWLY(9),
        SAP_PARKINNOTI_INSTOPPUTFWDGEAR(10),
        SAP_PARKINNOTI_INDRVFWDSLOWLY(11),
        SAP_PARKINNOTI_INSTOPPUTREVGEAR(12),
        SAP_PARKINNOTI_INREVSLOWLY(13),
        SAP_PARKINNOTI_INFINISHED(14),
        SAP_PARKINNOTI_INFAILTOOMANYMOVES(15),
        SAP_PARKINNOTI_INTEMPNOTAVAIL(16),
        SAP_PARKINNOTI_INCANCELHIGHSPEED(17),
        SAP_PARKINNOTI_INCANCELSLIPPERYROAD(18),
        SAP_PARKINNOTI_INCANCELTRAILERCONNECT(19),
        SAP_PARKINNOTI_INCANCELSTEERINGINTERVENTION(20),
        SAP_PARKINNOTI_INCANCELDRIVERDEACTIVATION(21),
        SAP_PARKINNOTI_INCANCELWRONGGEAR(22),
        SAP_PARKINNOTI_INRESUMED(23),
        SAP_PARKINNOTI_INEMERGENCYBRAKEACTIVATED(24),
        SAP_PARKINNOTI_INEMERGENCYBRAKEDISABLED(25),
        SAP_PARKINNOTI_INNONOTIFICATION(26);

        public static final int SAP_PARKINNOTI_INCANCELDRIVERDEACTIVATION_VALUE = 21;
        public static final int SAP_PARKINNOTI_INCANCELHIGHSPEED_VALUE = 17;
        public static final int SAP_PARKINNOTI_INCANCELSLIPPERYROAD_VALUE = 18;
        public static final int SAP_PARKINNOTI_INCANCELSTEERINGINTERVENTION_VALUE = 20;
        public static final int SAP_PARKINNOTI_INCANCELTRAILERCONNECT_VALUE = 19;
        public static final int SAP_PARKINNOTI_INCANCELWRONGGEAR_VALUE = 22;
        public static final int SAP_PARKINNOTI_INDRVFWDSLOWLY_VALUE = 11;
        public static final int SAP_PARKINNOTI_INEMERGENCYBRAKEACTIVATED_VALUE = 24;
        public static final int SAP_PARKINNOTI_INEMERGENCYBRAKEDISABLED_VALUE = 25;
        public static final int SAP_PARKINNOTI_INFAILTOOMANYMOVES_VALUE = 15;
        public static final int SAP_PARKINNOTI_INFINISHED_VALUE = 14;
        public static final int SAP_PARKINNOTI_INFIRSTREVSLOWLY_VALUE = 9;
        public static final int SAP_PARKINNOTI_INLOOKAROUNDLEFT_VALUE = 7;
        public static final int SAP_PARKINNOTI_INLOOKAROUNDRIGHT_VALUE = 8;
        public static final int SAP_PARKINNOTI_INNONOTIFICATION_VALUE = 26;
        public static final int SAP_PARKINNOTI_INOVERSPEEDSCAN_VALUE = 3;
        public static final int SAP_PARKINNOTI_INPARKFOUNDSTOP_VALUE = 4;
        public static final int SAP_PARKINNOTI_INPUTREVGEARAGAIN_VALUE = 6;
        public static final int SAP_PARKINNOTI_INPUTREVGEAR_VALUE = 5;
        public static final int SAP_PARKINNOTI_INRESUMED_VALUE = 23;
        public static final int SAP_PARKINNOTI_INREVSLOWLY_VALUE = 13;
        public static final int SAP_PARKINNOTI_INSCANLEFT_VALUE = 1;
        public static final int SAP_PARKINNOTI_INSCANRIGHT_VALUE = 0;
        public static final int SAP_PARKINNOTI_INSLOTFOUNDCONFWD_VALUE = 2;
        public static final int SAP_PARKINNOTI_INSTOPPUTFWDGEAR_VALUE = 10;
        public static final int SAP_PARKINNOTI_INSTOPPUTREVGEAR_VALUE = 12;
        public static final int SAP_PARKINNOTI_INTEMPNOTAVAIL_VALUE = 16;
        private static final Internal.EnumLiteMap<SAPParkInNotificationValues> internalValueMap = new Internal.EnumLiteMap<SAPParkInNotificationValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.SAPParkInNotificationValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SAPParkInNotificationValues findValueByNumber(int number) {
                return SAPParkInNotificationValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static SAPParkInNotificationValues valueOf(int value) {
            return forNumber(value);
        }

        public static SAPParkInNotificationValues forNumber(int value) {
            switch (value) {
                case 0:
                    return SAP_PARKINNOTI_INSCANRIGHT;
                case 1:
                    return SAP_PARKINNOTI_INSCANLEFT;
                case 2:
                    return SAP_PARKINNOTI_INSLOTFOUNDCONFWD;
                case 3:
                    return SAP_PARKINNOTI_INOVERSPEEDSCAN;
                case 4:
                    return SAP_PARKINNOTI_INPARKFOUNDSTOP;
                case 5:
                    return SAP_PARKINNOTI_INPUTREVGEAR;
                case 6:
                    return SAP_PARKINNOTI_INPUTREVGEARAGAIN;
                case 7:
                    return SAP_PARKINNOTI_INLOOKAROUNDLEFT;
                case 8:
                    return SAP_PARKINNOTI_INLOOKAROUNDRIGHT;
                case 9:
                    return SAP_PARKINNOTI_INFIRSTREVSLOWLY;
                case 10:
                    return SAP_PARKINNOTI_INSTOPPUTFWDGEAR;
                case 11:
                    return SAP_PARKINNOTI_INDRVFWDSLOWLY;
                case 12:
                    return SAP_PARKINNOTI_INSTOPPUTREVGEAR;
                case 13:
                    return SAP_PARKINNOTI_INREVSLOWLY;
                case 14:
                    return SAP_PARKINNOTI_INFINISHED;
                case 15:
                    return SAP_PARKINNOTI_INFAILTOOMANYMOVES;
                case 16:
                    return SAP_PARKINNOTI_INTEMPNOTAVAIL;
                case 17:
                    return SAP_PARKINNOTI_INCANCELHIGHSPEED;
                case 18:
                    return SAP_PARKINNOTI_INCANCELSLIPPERYROAD;
                case 19:
                    return SAP_PARKINNOTI_INCANCELTRAILERCONNECT;
                case 20:
                    return SAP_PARKINNOTI_INCANCELSTEERINGINTERVENTION;
                case 21:
                    return SAP_PARKINNOTI_INCANCELDRIVERDEACTIVATION;
                case 22:
                    return SAP_PARKINNOTI_INCANCELWRONGGEAR;
                case 23:
                    return SAP_PARKINNOTI_INRESUMED;
                case 24:
                    return SAP_PARKINNOTI_INEMERGENCYBRAKEACTIVATED;
                case 25:
                    return SAP_PARKINNOTI_INEMERGENCYBRAKEDISABLED;
                case 26:
                    return SAP_PARKINNOTI_INNONOTIFICATION;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SAPParkInNotificationValues> internalGetValueMap() {
            return internalValueMap;
        }

        SAPParkInNotificationValues(int value) {
            this.value = value;
        }
    }

    public enum SAPParkOutNotificationValues implements Internal.EnumLite {
        SAP_PARKOUTNOTI_OUTSELECTPARKOUTCONFIRM(0),
        SAP_PARKOUTNOTI_OUTSELECTPARKOUT(1),
        SAP_PARKOUTNOTI_OUTSCANLEFT(2),
        SAP_PARKOUTNOTI_OUTSCANRIGHT(3),
        SAP_PARKOUTNOTI_OUTCHANGEGEAR(4),
        SAP_PARKOUTNOTI_OUTCHANGEGEARREV(5),
        SAP_PARKOUTNOTI_OUTLOOKAROUNDLEFT(6),
        SAP_PARKOUTNOTI_OUTLOOKAROUNDRIGHT(7),
        SAP_PARKOUTNOTI_OUTREVSLOWLY(8),
        SAP_PARKOUTNOTI_OUTSTOPPUTFWDGEAR(9),
        SAP_PARKOUTNOTI_OUTDRVFWDSLOWLY(10),
        SAP_PARKOUTNOTI_OUTSTOPPUTREVGEAR(11),
        SAP_PARKOUTNOTI_OUTFINISHED(12),
        SAP_PARKOUTNOTI_OUTFAILTOOMANYMOVES(13),
        SAP_PARKOUTNOTI_OUTSLOTTOOSMALL(14),
        SAP_PARKOUTNOTI_OUTFAILNOPATH(15),
        SAP_PARKOUTNOTI_OUTTEMPNOTAVAIL(16),
        SAP_PARKOUTNOTI_OUTCANCELHIGHSPEED(17),
        SAP_PARKOUTNOTI_OUTCANCELSLIPPERYROAD(18),
        SAP_PARKOUTNOTI_OUTCANCELTRAILERCONNECT(19),
        SAP_PARKOUTNOTI_OUTCANCELSTEERINGINTERVENTION(20),
        SAP_PARKOUTNOTI_OUTCANCELDRIVERDEACTIVATION(21),
        SAP_PARKOUTNOTI_OUTRESUMED(22),
        SAP_PARKOUTNOTI_OUTEMERGENCYBRAKEACTIVATED(23),
        SAP_PARKOUTNOTI_OUTEMERGENCYBRAKEDISABLED(24),
        SAP_PARKOUTNOTI_OUTNONOTIFICATION(25);

        public static final int SAP_PARKOUTNOTI_OUTCANCELDRIVERDEACTIVATION_VALUE = 21;
        public static final int SAP_PARKOUTNOTI_OUTCANCELHIGHSPEED_VALUE = 17;
        public static final int SAP_PARKOUTNOTI_OUTCANCELSLIPPERYROAD_VALUE = 18;
        public static final int SAP_PARKOUTNOTI_OUTCANCELSTEERINGINTERVENTION_VALUE = 20;
        public static final int SAP_PARKOUTNOTI_OUTCANCELTRAILERCONNECT_VALUE = 19;
        public static final int SAP_PARKOUTNOTI_OUTCHANGEGEARREV_VALUE = 5;
        public static final int SAP_PARKOUTNOTI_OUTCHANGEGEAR_VALUE = 4;
        public static final int SAP_PARKOUTNOTI_OUTDRVFWDSLOWLY_VALUE = 10;
        public static final int SAP_PARKOUTNOTI_OUTEMERGENCYBRAKEACTIVATED_VALUE = 23;
        public static final int SAP_PARKOUTNOTI_OUTEMERGENCYBRAKEDISABLED_VALUE = 24;
        public static final int SAP_PARKOUTNOTI_OUTFAILNOPATH_VALUE = 15;
        public static final int SAP_PARKOUTNOTI_OUTFAILTOOMANYMOVES_VALUE = 13;
        public static final int SAP_PARKOUTNOTI_OUTFINISHED_VALUE = 12;
        public static final int SAP_PARKOUTNOTI_OUTLOOKAROUNDLEFT_VALUE = 6;
        public static final int SAP_PARKOUTNOTI_OUTLOOKAROUNDRIGHT_VALUE = 7;
        public static final int SAP_PARKOUTNOTI_OUTNONOTIFICATION_VALUE = 25;
        public static final int SAP_PARKOUTNOTI_OUTRESUMED_VALUE = 22;
        public static final int SAP_PARKOUTNOTI_OUTREVSLOWLY_VALUE = 8;
        public static final int SAP_PARKOUTNOTI_OUTSCANLEFT_VALUE = 2;
        public static final int SAP_PARKOUTNOTI_OUTSCANRIGHT_VALUE = 3;
        public static final int SAP_PARKOUTNOTI_OUTSELECTPARKOUTCONFIRM_VALUE = 0;
        public static final int SAP_PARKOUTNOTI_OUTSELECTPARKOUT_VALUE = 1;
        public static final int SAP_PARKOUTNOTI_OUTSLOTTOOSMALL_VALUE = 14;
        public static final int SAP_PARKOUTNOTI_OUTSTOPPUTFWDGEAR_VALUE = 9;
        public static final int SAP_PARKOUTNOTI_OUTSTOPPUTREVGEAR_VALUE = 11;
        public static final int SAP_PARKOUTNOTI_OUTTEMPNOTAVAIL_VALUE = 16;
        private static final Internal.EnumLiteMap<SAPParkOutNotificationValues> internalValueMap = new Internal.EnumLiteMap<SAPParkOutNotificationValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.SAPParkOutNotificationValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SAPParkOutNotificationValues findValueByNumber(int number) {
                return SAPParkOutNotificationValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static SAPParkOutNotificationValues valueOf(int value) {
            return forNumber(value);
        }

        public static SAPParkOutNotificationValues forNumber(int value) {
            switch (value) {
                case 0:
                    return SAP_PARKOUTNOTI_OUTSELECTPARKOUTCONFIRM;
                case 1:
                    return SAP_PARKOUTNOTI_OUTSELECTPARKOUT;
                case 2:
                    return SAP_PARKOUTNOTI_OUTSCANLEFT;
                case 3:
                    return SAP_PARKOUTNOTI_OUTSCANRIGHT;
                case 4:
                    return SAP_PARKOUTNOTI_OUTCHANGEGEAR;
                case 5:
                    return SAP_PARKOUTNOTI_OUTCHANGEGEARREV;
                case 6:
                    return SAP_PARKOUTNOTI_OUTLOOKAROUNDLEFT;
                case 7:
                    return SAP_PARKOUTNOTI_OUTLOOKAROUNDRIGHT;
                case 8:
                    return SAP_PARKOUTNOTI_OUTREVSLOWLY;
                case 9:
                    return SAP_PARKOUTNOTI_OUTSTOPPUTFWDGEAR;
                case 10:
                    return SAP_PARKOUTNOTI_OUTDRVFWDSLOWLY;
                case 11:
                    return SAP_PARKOUTNOTI_OUTSTOPPUTREVGEAR;
                case 12:
                    return SAP_PARKOUTNOTI_OUTFINISHED;
                case 13:
                    return SAP_PARKOUTNOTI_OUTFAILTOOMANYMOVES;
                case 14:
                    return SAP_PARKOUTNOTI_OUTSLOTTOOSMALL;
                case 15:
                    return SAP_PARKOUTNOTI_OUTFAILNOPATH;
                case 16:
                    return SAP_PARKOUTNOTI_OUTTEMPNOTAVAIL;
                case 17:
                    return SAP_PARKOUTNOTI_OUTCANCELHIGHSPEED;
                case 18:
                    return SAP_PARKOUTNOTI_OUTCANCELSLIPPERYROAD;
                case 19:
                    return SAP_PARKOUTNOTI_OUTCANCELTRAILERCONNECT;
                case 20:
                    return SAP_PARKOUTNOTI_OUTCANCELSTEERINGINTERVENTION;
                case 21:
                    return SAP_PARKOUTNOTI_OUTCANCELDRIVERDEACTIVATION;
                case 22:
                    return SAP_PARKOUTNOTI_OUTRESUMED;
                case 23:
                    return SAP_PARKOUTNOTI_OUTEMERGENCYBRAKEACTIVATED;
                case 24:
                    return SAP_PARKOUTNOTI_OUTEMERGENCYBRAKEDISABLED;
                case 25:
                    return SAP_PARKOUTNOTI_OUTNONOTIFICATION;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SAPParkOutNotificationValues> internalGetValueMap() {
            return internalValueMap;
        }

        SAPParkOutNotificationValues(int value) {
            this.value = value;
        }
    }

    public enum PACPa3DFixedPosnValues implements Internal.EnumLite {
        PAC_PA_3DFIXEDPOSN_OFF(0),
        PAC_PA_3DFIXEDPOSN_FRONTCENTER(1),
        PAC_PA_3DFIXEDPOSN_FRONTRIGHT(2),
        PAC_PA_3DFIXEDPOSN_FRONTLEFT(3),
        PAC_PA_3DFIXEDPOSN_LEFT(4),
        PAC_PA_3DFIXEDPOSN_RIGHT(5),
        PAC_PA_3DFIXEDPOSN_REARCENTER(6),
        PAC_PA_3DFIXEDPOSN_REARLEFT(7),
        PAC_PA_3DFIXEDPOSN_REARRIGHT(8);

        public static final int PAC_PA_3DFIXEDPOSN_FRONTCENTER_VALUE = 1;
        public static final int PAC_PA_3DFIXEDPOSN_FRONTLEFT_VALUE = 3;
        public static final int PAC_PA_3DFIXEDPOSN_FRONTRIGHT_VALUE = 2;
        public static final int PAC_PA_3DFIXEDPOSN_LEFT_VALUE = 4;
        public static final int PAC_PA_3DFIXEDPOSN_OFF_VALUE = 0;
        public static final int PAC_PA_3DFIXEDPOSN_REARCENTER_VALUE = 6;
        public static final int PAC_PA_3DFIXEDPOSN_REARLEFT_VALUE = 7;
        public static final int PAC_PA_3DFIXEDPOSN_REARRIGHT_VALUE = 8;
        public static final int PAC_PA_3DFIXEDPOSN_RIGHT_VALUE = 5;
        private static final Internal.EnumLiteMap<PACPa3DFixedPosnValues> internalValueMap = new Internal.EnumLiteMap<PACPa3DFixedPosnValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PACPa3DFixedPosnValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PACPa3DFixedPosnValues findValueByNumber(int number) {
                return PACPa3DFixedPosnValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static PACPa3DFixedPosnValues valueOf(int value) {
            return forNumber(value);
        }

        public static PACPa3DFixedPosnValues forNumber(int value) {
            switch (value) {
                case 0:
                    return PAC_PA_3DFIXEDPOSN_OFF;
                case 1:
                    return PAC_PA_3DFIXEDPOSN_FRONTCENTER;
                case 2:
                    return PAC_PA_3DFIXEDPOSN_FRONTRIGHT;
                case 3:
                    return PAC_PA_3DFIXEDPOSN_FRONTLEFT;
                case 4:
                    return PAC_PA_3DFIXEDPOSN_LEFT;
                case 5:
                    return PAC_PA_3DFIXEDPOSN_RIGHT;
                case 6:
                    return PAC_PA_3DFIXEDPOSN_REARCENTER;
                case 7:
                    return PAC_PA_3DFIXEDPOSN_REARLEFT;
                case 8:
                    return PAC_PA_3DFIXEDPOSN_REARRIGHT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<PACPa3DFixedPosnValues> internalGetValueMap() {
            return internalValueMap;
        }

        PACPa3DFixedPosnValues(int value) {
            this.value = value;
        }
    }

    public enum PACHandshakeValues implements Internal.EnumLite {
        PAC_HANDSHAKE_OK(0),
        PAC_HANDSHAKE_ERROR(1);

        public static final int PAC_HANDSHAKE_ERROR_VALUE = 1;
        public static final int PAC_HANDSHAKE_OK_VALUE = 0;
        private static final Internal.EnumLiteMap<PACHandshakeValues> internalValueMap = new Internal.EnumLiteMap<PACHandshakeValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PACHandshakeValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PACHandshakeValues findValueByNumber(int number) {
                return PACHandshakeValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static PACHandshakeValues valueOf(int value) {
            return forNumber(value);
        }

        public static PACHandshakeValues forNumber(int value) {
            switch (value) {
                case 0:
                    return PAC_HANDSHAKE_OK;
                case 1:
                    return PAC_HANDSHAKE_ERROR;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<PACHandshakeValues> internalGetValueMap() {
            return internalValueMap;
        }

        PACHandshakeValues(int value) {
            this.value = value;
        }
    }

    public enum PACFaultMsgValues implements Internal.EnumLite {
        PAC_FAULTMSG_OFF(0),
        PAC_FAULTMSG_NOTAVL(1),
        PAC_FAULTMSG_SRVRQRD(2);

        public static final int PAC_FAULTMSG_NOTAVL_VALUE = 1;
        public static final int PAC_FAULTMSG_OFF_VALUE = 0;
        public static final int PAC_FAULTMSG_SRVRQRD_VALUE = 2;
        private static final Internal.EnumLiteMap<PACFaultMsgValues> internalValueMap = new Internal.EnumLiteMap<PACFaultMsgValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PACFaultMsgValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PACFaultMsgValues findValueByNumber(int number) {
                return PACFaultMsgValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static PACFaultMsgValues valueOf(int value) {
            return forNumber(value);
        }

        public static PACFaultMsgValues forNumber(int value) {
            switch (value) {
                case 0:
                    return PAC_FAULTMSG_OFF;
                case 1:
                    return PAC_FAULTMSG_NOTAVL;
                case 2:
                    return PAC_FAULTMSG_SRVRQRD;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<PACFaultMsgValues> internalGetValueMap() {
            return internalValueMap;
        }

        PACFaultMsgValues(int value) {
            this.value = value;
        }
    }

    public enum PASBackgroundValues implements Internal.EnumLite {
        PAS_BACKGROUND_TOPVIEW(0),
        PAS_BACKGROUND_BLACK(1);

        public static final int PAS_BACKGROUND_BLACK_VALUE = 1;
        public static final int PAS_BACKGROUND_TOPVIEW_VALUE = 0;
        private static final Internal.EnumLiteMap<PASBackgroundValues> internalValueMap = new Internal.EnumLiteMap<PASBackgroundValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PASBackgroundValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PASBackgroundValues findValueByNumber(int number) {
                return PASBackgroundValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static PASBackgroundValues valueOf(int value) {
            return forNumber(value);
        }

        public static PASBackgroundValues forNumber(int value) {
            switch (value) {
                case 0:
                    return PAS_BACKGROUND_TOPVIEW;
                case 1:
                    return PAS_BACKGROUND_BLACK;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<PASBackgroundValues> internalGetValueMap() {
            return internalValueMap;
        }

        PASBackgroundValues(int value) {
            this.value = value;
        }
    }

    public enum ProfileIdValues implements Internal.EnumLite {
        ProfUkwn(0),
        Prof1(1),
        Prof2(2),
        Prof3(3),
        Prof4(4),
        Prof5(5),
        Prof6(6),
        Prof7(7),
        Prof8(8),
        Prof9(9),
        Prof10(10),
        Prof11(11),
        Prof12(12),
        Prof13(13),
        Resd14(14),
        ProfAll(15);

        public static final int Prof10_VALUE = 10;
        public static final int Prof11_VALUE = 11;
        public static final int Prof12_VALUE = 12;
        public static final int Prof13_VALUE = 13;
        public static final int Prof1_VALUE = 1;
        public static final int Prof2_VALUE = 2;
        public static final int Prof3_VALUE = 3;
        public static final int Prof4_VALUE = 4;
        public static final int Prof5_VALUE = 5;
        public static final int Prof6_VALUE = 6;
        public static final int Prof7_VALUE = 7;
        public static final int Prof8_VALUE = 8;
        public static final int Prof9_VALUE = 9;
        public static final int ProfAll_VALUE = 15;
        public static final int ProfUkwn_VALUE = 0;
        public static final int Resd14_VALUE = 14;
        private static final Internal.EnumLiteMap<ProfileIdValues> internalValueMap = new Internal.EnumLiteMap<ProfileIdValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.ProfileIdValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ProfileIdValues findValueByNumber(int number) {
                return ProfileIdValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static ProfileIdValues valueOf(int value) {
            return forNumber(value);
        }

        public static ProfileIdValues forNumber(int value) {
            switch (value) {
                case 0:
                    return ProfUkwn;
                case 1:
                    return Prof1;
                case 2:
                    return Prof2;
                case 3:
                    return Prof3;
                case 4:
                    return Prof4;
                case 5:
                    return Prof5;
                case 6:
                    return Prof6;
                case 7:
                    return Prof7;
                case 8:
                    return Prof8;
                case 9:
                    return Prof9;
                case 10:
                    return Prof10;
                case 11:
                    return Prof11;
                case 12:
                    return Prof12;
                case 13:
                    return Prof13;
                case 14:
                    return Resd14;
                case 15:
                    return ProfAll;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<ProfileIdValues> internalGetValueMap() {
            return internalValueMap;
        }

        ProfileIdValues(int value) {
            this.value = value;
        }
    }

    public enum RCTAVolumeSettingValues implements Internal.EnumLite {
        RCTA_VOLUMESETTING_OFF(0),
        RCTA_VOLUMESETTING_LOW(1),
        RCTA_VOLUMESETTING_MID(2),
        RCTA_VOLUMESETTING_HIGH(3);

        public static final int RCTA_VOLUMESETTING_HIGH_VALUE = 3;
        public static final int RCTA_VOLUMESETTING_LOW_VALUE = 1;
        public static final int RCTA_VOLUMESETTING_MID_VALUE = 2;
        public static final int RCTA_VOLUMESETTING_OFF_VALUE = 0;
        private static final Internal.EnumLiteMap<RCTAVolumeSettingValues> internalValueMap = new Internal.EnumLiteMap<RCTAVolumeSettingValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.RCTAVolumeSettingValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public RCTAVolumeSettingValues findValueByNumber(int number) {
                return RCTAVolumeSettingValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static RCTAVolumeSettingValues valueOf(int value) {
            return forNumber(value);
        }

        public static RCTAVolumeSettingValues forNumber(int value) {
            switch (value) {
                case 0:
                    return RCTA_VOLUMESETTING_OFF;
                case 1:
                    return RCTA_VOLUMESETTING_LOW;
                case 2:
                    return RCTA_VOLUMESETTING_MID;
                case 3:
                    return RCTA_VOLUMESETTING_HIGH;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<RCTAVolumeSettingValues> internalGetValueMap() {
            return internalValueMap;
        }

        RCTAVolumeSettingValues(int value) {
            this.value = value;
        }
    }

    public enum OACSValues implements Internal.EnumLite {
        OACS_Off(0),
        OACS_NotOk(1),
        OACS_Ok(2);

        public static final int OACS_NotOk_VALUE = 1;
        public static final int OACS_Off_VALUE = 0;
        public static final int OACS_Ok_VALUE = 2;
        private static final Internal.EnumLiteMap<OACSValues> internalValueMap = new Internal.EnumLiteMap<OACSValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.OACSValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public OACSValues findValueByNumber(int number) {
                return OACSValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static OACSValues valueOf(int value) {
            return forNumber(value);
        }

        public static OACSValues forNumber(int value) {
            switch (value) {
                case 0:
                    return OACS_Off;
                case 1:
                    return OACS_NotOk;
                case 2:
                    return OACS_Ok;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<OACSValues> internalGetValueMap() {
            return internalValueMap;
        }

        OACSValues(int value) {
            this.value = value;
        }
    }

    public enum CalibrationModeValues implements Internal.EnumLite {
        CAL_NORMAL(0),
        CAL_CALIBRATION(1);

        public static final int CAL_CALIBRATION_VALUE = 1;
        public static final int CAL_NORMAL_VALUE = 0;
        private static final Internal.EnumLiteMap<CalibrationModeValues> internalValueMap = new Internal.EnumLiteMap<CalibrationModeValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.CalibrationModeValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public CalibrationModeValues findValueByNumber(int number) {
                return CalibrationModeValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static CalibrationModeValues valueOf(int value) {
            return forNumber(value);
        }

        public static CalibrationModeValues forNumber(int value) {
            switch (value) {
                case 0:
                    return CAL_NORMAL;
                case 1:
                    return CAL_CALIBRATION;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CalibrationModeValues> internalGetValueMap() {
            return internalValueMap;
        }

        CalibrationModeValues(int value) {
            this.value = value;
        }
    }

    public enum SpeechRoofControlValues implements Internal.EnumLite {
        ROOFCTRL_IDLE(0),
        ROOFCTRL_CLOSE_SUNROOF(1),
        ROOFCTRL_HALF_OPEN_SUNROOF(2),
        ROOFCTRL_OPEN_SUNROOF(3),
        ROOFCTRL_CLOSE_SUNCURT(4),
        ROOFCTRL_OPEN_SUNCURT(5),
        ROOFCTRL_TILT_OPEN(6),
        ROOFCTRL_STOP(7);

        public static final int ROOFCTRL_CLOSE_SUNCURT_VALUE = 4;
        public static final int ROOFCTRL_CLOSE_SUNROOF_VALUE = 1;
        public static final int ROOFCTRL_HALF_OPEN_SUNROOF_VALUE = 2;
        public static final int ROOFCTRL_IDLE_VALUE = 0;
        public static final int ROOFCTRL_OPEN_SUNCURT_VALUE = 5;
        public static final int ROOFCTRL_OPEN_SUNROOF_VALUE = 3;
        public static final int ROOFCTRL_STOP_VALUE = 7;
        public static final int ROOFCTRL_TILT_OPEN_VALUE = 6;
        private static final Internal.EnumLiteMap<SpeechRoofControlValues> internalValueMap = new Internal.EnumLiteMap<SpeechRoofControlValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.SpeechRoofControlValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SpeechRoofControlValues findValueByNumber(int number) {
                return SpeechRoofControlValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static SpeechRoofControlValues valueOf(int value) {
            return forNumber(value);
        }

        public static SpeechRoofControlValues forNumber(int value) {
            switch (value) {
                case 0:
                    return ROOFCTRL_IDLE;
                case 1:
                    return ROOFCTRL_CLOSE_SUNROOF;
                case 2:
                    return ROOFCTRL_HALF_OPEN_SUNROOF;
                case 3:
                    return ROOFCTRL_OPEN_SUNROOF;
                case 4:
                    return ROOFCTRL_CLOSE_SUNCURT;
                case 5:
                    return ROOFCTRL_OPEN_SUNCURT;
                case 6:
                    return ROOFCTRL_TILT_OPEN;
                case 7:
                    return ROOFCTRL_STOP;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SpeechRoofControlValues> internalGetValueMap() {
            return internalValueMap;
        }

        SpeechRoofControlValues(int value) {
            this.value = value;
        }
    }

    public enum SpeechTailControlValues implements Internal.EnumLite {
        TAILCTRL_IDLE(0),
        TAILCTRL_CLOSE(1),
        TAILCTRL_OPEN(2),
        TAILCTRL_STOP(3);

        public static final int TAILCTRL_CLOSE_VALUE = 1;
        public static final int TAILCTRL_IDLE_VALUE = 0;
        public static final int TAILCTRL_OPEN_VALUE = 2;
        public static final int TAILCTRL_STOP_VALUE = 3;
        private static final Internal.EnumLiteMap<SpeechTailControlValues> internalValueMap = new Internal.EnumLiteMap<SpeechTailControlValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.SpeechTailControlValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SpeechTailControlValues findValueByNumber(int number) {
                return SpeechTailControlValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static SpeechTailControlValues valueOf(int value) {
            return forNumber(value);
        }

        public static SpeechTailControlValues forNumber(int value) {
            switch (value) {
                case 0:
                    return TAILCTRL_IDLE;
                case 1:
                    return TAILCTRL_CLOSE;
                case 2:
                    return TAILCTRL_OPEN;
                case 3:
                    return TAILCTRL_STOP;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<SpeechTailControlValues> internalGetValueMap() {
            return internalValueMap;
        }

        SpeechTailControlValues(int value) {
            this.value = value;
        }
    }

    public enum ManualResetTripValues implements Internal.EnumLite {
        NOT_TRIGGERED(0),
        TRIGGERED(1);

        public static final int NOT_TRIGGERED_VALUE = 0;
        public static final int TRIGGERED_VALUE = 1;
        private static final Internal.EnumLiteMap<ManualResetTripValues> internalValueMap = new Internal.EnumLiteMap<ManualResetTripValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.ManualResetTripValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ManualResetTripValues findValueByNumber(int number) {
                return ManualResetTripValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static ManualResetTripValues valueOf(int value) {
            return forNumber(value);
        }

        public static ManualResetTripValues forNumber(int value) {
            switch (value) {
                case 0:
                    return NOT_TRIGGERED;
                case 1:
                    return TRIGGERED;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<ManualResetTripValues> internalGetValueMap() {
            return internalValueMap;
        }

        ManualResetTripValues(int value) {
            this.value = value;
        }
    }

    public enum EngCooltIndcnValues implements Internal.EnumLite {
        MsgNoWarn(0),
        EngTHiToSpdRedn(1),
        EngTHiToStopSafe(2),
        EngTHiToEngStop(3),
        EngTHiToMan(4),
        CooltLvlLoToEngStop(5),
        CooltLvlLoToStopSafe(6),
        CooltLvlLoToMan(7),
        CooltLvlLoToLvlChk(8),
        MsgSrvRqrd(9);

        public static final int CooltLvlLoToEngStop_VALUE = 5;
        public static final int CooltLvlLoToLvlChk_VALUE = 8;
        public static final int CooltLvlLoToMan_VALUE = 7;
        public static final int CooltLvlLoToStopSafe_VALUE = 6;
        public static final int EngTHiToEngStop_VALUE = 3;
        public static final int EngTHiToMan_VALUE = 4;
        public static final int EngTHiToSpdRedn_VALUE = 1;
        public static final int EngTHiToStopSafe_VALUE = 2;
        public static final int MsgNoWarn_VALUE = 0;
        public static final int MsgSrvRqrd_VALUE = 9;
        private static final Internal.EnumLiteMap<EngCooltIndcnValues> internalValueMap = new Internal.EnumLiteMap<EngCooltIndcnValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.EngCooltIndcnValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public EngCooltIndcnValues findValueByNumber(int number) {
                return EngCooltIndcnValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static EngCooltIndcnValues valueOf(int value) {
            return forNumber(value);
        }

        public static EngCooltIndcnValues forNumber(int value) {
            switch (value) {
                case 0:
                    return MsgNoWarn;
                case 1:
                    return EngTHiToSpdRedn;
                case 2:
                    return EngTHiToStopSafe;
                case 3:
                    return EngTHiToEngStop;
                case 4:
                    return EngTHiToMan;
                case 5:
                    return CooltLvlLoToEngStop;
                case 6:
                    return CooltLvlLoToStopSafe;
                case 7:
                    return CooltLvlLoToMan;
                case 8:
                    return CooltLvlLoToLvlChk;
                case 9:
                    return MsgSrvRqrd;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<EngCooltIndcnValues> internalGetValueMap() {
            return internalValueMap;
        }

        EngCooltIndcnValues(int value) {
            this.value = value;
        }
    }

    public enum EngOilLvlStsValues implements Internal.EnumLite {
        EngOilLvlSts1_OilLvlOk(0),
        EngOilLvlSts1_OilLvlLo1(1),
        EngOilLvlSts1_OilLvlLo2(2),
        EngOilLvlSts1_OilLvlHi(3),
        EngOilLvlSts1_OilLvlSrvRqrd(4),
        EngOilLvlSts1_Resd(5);

        public static final int EngOilLvlSts1_OilLvlHi_VALUE = 3;
        public static final int EngOilLvlSts1_OilLvlLo1_VALUE = 1;
        public static final int EngOilLvlSts1_OilLvlLo2_VALUE = 2;
        public static final int EngOilLvlSts1_OilLvlOk_VALUE = 0;
        public static final int EngOilLvlSts1_OilLvlSrvRqrd_VALUE = 4;
        public static final int EngOilLvlSts1_Resd_VALUE = 5;
        private static final Internal.EnumLiteMap<EngOilLvlStsValues> internalValueMap = new Internal.EnumLiteMap<EngOilLvlStsValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.EngOilLvlStsValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public EngOilLvlStsValues findValueByNumber(int number) {
                return EngOilLvlStsValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static EngOilLvlStsValues valueOf(int value) {
            return forNumber(value);
        }

        public static EngOilLvlStsValues forNumber(int value) {
            switch (value) {
                case 0:
                    return EngOilLvlSts1_OilLvlOk;
                case 1:
                    return EngOilLvlSts1_OilLvlLo1;
                case 2:
                    return EngOilLvlSts1_OilLvlLo2;
                case 3:
                    return EngOilLvlSts1_OilLvlHi;
                case 4:
                    return EngOilLvlSts1_OilLvlSrvRqrd;
                case 5:
                    return EngOilLvlSts1_Resd;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<EngOilLvlStsValues> internalGetValueMap() {
            return internalValueMap;
        }

        EngOilLvlStsValues(int value) {
            this.value = value;
        }
    }

    public enum FuLvlLoWarnValues implements Internal.EnumLite {
        Trig1_NoTrig(0),
        Trig1_Trig(1);

        public static final int Trig1_NoTrig_VALUE = 0;
        public static final int Trig1_Trig_VALUE = 1;
        private static final Internal.EnumLiteMap<FuLvlLoWarnValues> internalValueMap = new Internal.EnumLiteMap<FuLvlLoWarnValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.FuLvlLoWarnValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public FuLvlLoWarnValues findValueByNumber(int number) {
                return FuLvlLoWarnValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static FuLvlLoWarnValues valueOf(int value) {
            return forNumber(value);
        }

        public static FuLvlLoWarnValues forNumber(int value) {
            switch (value) {
                case 0:
                    return Trig1_NoTrig;
                case 1:
                    return Trig1_Trig;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<FuLvlLoWarnValues> internalGetValueMap() {
            return internalValueMap;
        }

        FuLvlLoWarnValues(int value) {
            this.value = value;
        }
    }

    public enum BrkFldLvlValues implements Internal.EnumLite {
        FldLvl_FldLvlHi(0),
        FldLvl_FldLvlLo(1);

        public static final int FldLvl_FldLvlHi_VALUE = 0;
        public static final int FldLvl_FldLvlLo_VALUE = 1;
        private static final Internal.EnumLiteMap<BrkFldLvlValues> internalValueMap = new Internal.EnumLiteMap<BrkFldLvlValues>() { // from class: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.BrkFldLvlValues.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public BrkFldLvlValues findValueByNumber(int number) {
                return BrkFldLvlValues.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static BrkFldLvlValues valueOf(int value) {
            return forNumber(value);
        }

        public static BrkFldLvlValues forNumber(int value) {
            switch (value) {
                case 0:
                    return FldLvl_FldLvlHi;
                case 1:
                    return FldLvl_FldLvlLo;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<BrkFldLvlValues> internalGetValueMap() {
            return internalValueMap;
        }

        BrkFldLvlValues(int value) {
            this.value = value;
        }
    }

    public static final class PublicAttrValue extends GeneratedMessageLite<PublicAttrValue, Builder> implements PublicAttrValueOrBuilder {
        public static final int AVAILABILITY_FIELD_NUMBER = 1;
        private static final PublicAttrValue DEFAULT_INSTANCE = new PublicAttrValue();
        public static final int DOUBLE_ARRAY_DATA_FIELD_NUMBER = 7;
        public static final int DOUBLE_DATA_FIELD_NUMBER = 5;
        public static final int FORMAT_FIELD_NUMBER = 2;
        public static final int INT32_DATA_FIELD_NUMBER = 4;
        public static final int LEVEL_FIELD_NUMBER = 8;
        private static volatile Parser<PublicAttrValue> PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 3;
        public static final int STRING_DATA_FIELD_NUMBER = 6;
        private int bitField0_;
        private Object data_;
        private int dataCase_ = 0;
        private int availability_ = 0;
        private int format_ = 0;
        private int status_ = 0;
        private Internal.DoubleList doubleArrayData_ = emptyDoubleList();
        private int level_ = 0;

        private PublicAttrValue() {
        }

        public enum DataCase implements Internal.EnumLite {
            INT32_DATA(4),
            DOUBLE_DATA(5),
            STRING_DATA(6),
            DATA_NOT_SET(0);

            private final int value;

            DataCase(int value) {
                this.value = value;
            }

            @Deprecated
            public static DataCase valueOf(int value) {
                return forNumber(value);
            }

            public static DataCase forNumber(int value) {
                if (value != 0) {
                    switch (value) {
                        case 4:
                            return INT32_DATA;
                        case 5:
                            return DOUBLE_DATA;
                        case 6:
                            return STRING_DATA;
                        default:
                            return null;
                    }
                }
                return DATA_NOT_SET;
            }

            @Override // com.google.protobuf.Internal.EnumLite
            public int getNumber() {
                return this.value;
            }
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public DataCase getDataCase() {
            return DataCase.forNumber(this.dataCase_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.dataCase_ = 0;
            this.data_ = null;
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public boolean hasAvailability() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public Availability getAvailability() {
            Availability result = Availability.forNumber(this.availability_);
            return result == null ? Availability.NOT_AVAILABLE : result;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAvailability(Availability value) {
            if (value == null) {
                throw new NullPointerException();
            }
            this.bitField0_ |= 1;
            this.availability_ = value.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAvailability() {
            this.bitField0_ &= -2;
            this.availability_ = 0;
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public boolean hasFormat() {
            return (this.bitField0_ & 2) == 2;
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public int getFormat() {
            return this.format_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFormat(int value) {
            this.bitField0_ |= 2;
            this.format_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFormat() {
            this.bitField0_ &= -3;
            this.format_ = 0;
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public boolean hasStatus() {
            return (this.bitField0_ & 4) == 4;
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public int getStatus() {
            return this.status_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatus(int value) {
            this.bitField0_ |= 4;
            this.status_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatus() {
            this.bitField0_ &= -5;
            this.status_ = 0;
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public boolean hasInt32Data() {
            return this.dataCase_ == 4;
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public int getInt32Data() {
            if (this.dataCase_ == 4) {
                return ((Integer) this.data_).intValue();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInt32Data(int value) {
            this.dataCase_ = 4;
            this.data_ = Integer.valueOf(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInt32Data() {
            if (this.dataCase_ == 4) {
                this.dataCase_ = 0;
                this.data_ = null;
            }
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public boolean hasDoubleData() {
            return this.dataCase_ == 5;
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public double getDoubleData() {
            if (this.dataCase_ == 5) {
                return ((Double) this.data_).doubleValue();
            }
            return 0.0d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDoubleData(double value) {
            this.dataCase_ = 5;
            this.data_ = Double.valueOf(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDoubleData() {
            if (this.dataCase_ == 5) {
                this.dataCase_ = 0;
                this.data_ = null;
            }
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public boolean hasStringData() {
            return this.dataCase_ == 6;
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public String getStringData() {
            if (this.dataCase_ != 6) {
                return "";
            }
            String ref = (String) this.data_;
            return ref;
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public ByteString getStringDataBytes() {
            String ref = "";
            if (this.dataCase_ == 6) {
                ref = (String) this.data_;
            }
            return ByteString.copyFromUtf8(ref);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStringData(String value) {
            if (value == null) {
                throw new NullPointerException();
            }
            this.dataCase_ = 6;
            this.data_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStringData() {
            if (this.dataCase_ == 6) {
                this.dataCase_ = 0;
                this.data_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStringDataBytes(ByteString value) {
            if (value == null) {
                throw new NullPointerException();
            }
            this.dataCase_ = 6;
            this.data_ = value.toStringUtf8();
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public List<Double> getDoubleArrayDataList() {
            return this.doubleArrayData_;
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public int getDoubleArrayDataCount() {
            return this.doubleArrayData_.size();
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public double getDoubleArrayData(int index) {
            return this.doubleArrayData_.getDouble(index);
        }

        private void ensureDoubleArrayDataIsMutable() {
            if (!this.doubleArrayData_.isModifiable()) {
                this.doubleArrayData_ = GeneratedMessageLite.mutableCopy(this.doubleArrayData_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDoubleArrayData(int index, double value) {
            ensureDoubleArrayDataIsMutable();
            this.doubleArrayData_.setDouble(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDoubleArrayData(double value) {
            ensureDoubleArrayDataIsMutable();
            this.doubleArrayData_.addDouble(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllDoubleArrayData(Iterable<? extends Double> values) {
            ensureDoubleArrayDataIsMutable();
            AbstractMessageLite.addAll(values, this.doubleArrayData_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDoubleArrayData() {
            this.doubleArrayData_ = emptyDoubleList();
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public boolean hasLevel() {
            return (this.bitField0_ & 64) == 64;
        }

        @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
        public int getLevel() {
            return this.level_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLevel(int value) {
            this.bitField0_ |= 64;
            this.level_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLevel() {
            this.bitField0_ &= -65;
            this.level_ = 0;
        }

        @Override // com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream output) throws IOException {
            if ((this.bitField0_ & 1) == 1) {
                output.writeEnum(1, this.availability_);
            }
            if ((this.bitField0_ & 2) == 2) {
                output.writeInt32(2, this.format_);
            }
            if ((this.bitField0_ & 4) == 4) {
                output.writeInt32(3, this.status_);
            }
            if (this.dataCase_ == 4) {
                output.writeSInt32(4, ((Integer) this.data_).intValue());
            }
            if (this.dataCase_ == 5) {
                output.writeDouble(5, ((Double) this.data_).doubleValue());
            }
            if (this.dataCase_ == 6) {
                output.writeString(6, getStringData());
            }
            for (int i = 0; i < this.doubleArrayData_.size(); i++) {
                output.writeDouble(7, this.doubleArrayData_.getDouble(i));
            }
            int i2 = this.bitField0_;
            if ((i2 & 64) == 64) {
                output.writeInt32(8, this.level_);
            }
            this.unknownFields.writeTo(output);
        }

        @Override // com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int size = this.memoizedSerializedSize;
            if (size != -1) {
                return size;
            }
            int size2 = (this.bitField0_ & 1) == 1 ? 0 + CodedOutputStream.computeEnumSize(1, this.availability_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                size2 += CodedOutputStream.computeInt32Size(2, this.format_);
            }
            if ((this.bitField0_ & 4) == 4) {
                size2 += CodedOutputStream.computeInt32Size(3, this.status_);
            }
            if (this.dataCase_ == 4) {
                size2 += CodedOutputStream.computeSInt32Size(4, ((Integer) this.data_).intValue());
            }
            if (this.dataCase_ == 5) {
                size2 += CodedOutputStream.computeDoubleSize(5, ((Double) this.data_).doubleValue());
            }
            if (this.dataCase_ == 6) {
                size2 += CodedOutputStream.computeStringSize(6, getStringData());
            }
            int dataSize = getDoubleArrayDataList().size() * 8;
            int size3 = size2 + dataSize + (1 * getDoubleArrayDataList().size());
            if ((this.bitField0_ & 64) == 64) {
                size3 += CodedOutputStream.computeInt32Size(8, this.level_);
            }
            int size4 = size3 + this.unknownFields.getSerializedSize();
            this.memoizedSerializedSize = size4;
            return size4;
        }

        public static PublicAttrValue parseFrom(ByteString data) throws InvalidProtocolBufferException {
            return (PublicAttrValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static PublicAttrValue parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return (PublicAttrValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static PublicAttrValue parseFrom(byte[] data) throws InvalidProtocolBufferException {
            return (PublicAttrValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static PublicAttrValue parseFrom(byte[] data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return (PublicAttrValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static PublicAttrValue parseFrom(InputStream input) throws IOException {
            return (PublicAttrValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
        }

        public static PublicAttrValue parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return (PublicAttrValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static PublicAttrValue parseDelimitedFrom(InputStream input) throws IOException {
            return (PublicAttrValue) parseDelimitedFrom(DEFAULT_INSTANCE, input);
        }

        public static PublicAttrValue parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return (PublicAttrValue) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static PublicAttrValue parseFrom(CodedInputStream input) throws IOException {
            return (PublicAttrValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
        }

        public static PublicAttrValue parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return (PublicAttrValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(PublicAttrValue prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<PublicAttrValue, Builder> implements PublicAttrValueOrBuilder {
            private Builder() {
                super(PublicAttrValue.DEFAULT_INSTANCE);
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public DataCase getDataCase() {
                return ((PublicAttrValue) this.instance).getDataCase();
            }

            public Builder clearData() {
                copyOnWrite();
                ((PublicAttrValue) this.instance).clearData();
                return this;
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public boolean hasAvailability() {
                return ((PublicAttrValue) this.instance).hasAvailability();
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public Availability getAvailability() {
                return ((PublicAttrValue) this.instance).getAvailability();
            }

            public Builder setAvailability(Availability value) {
                copyOnWrite();
                ((PublicAttrValue) this.instance).setAvailability(value);
                return this;
            }

            public Builder clearAvailability() {
                copyOnWrite();
                ((PublicAttrValue) this.instance).clearAvailability();
                return this;
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public boolean hasFormat() {
                return ((PublicAttrValue) this.instance).hasFormat();
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public int getFormat() {
                return ((PublicAttrValue) this.instance).getFormat();
            }

            public Builder setFormat(int value) {
                copyOnWrite();
                ((PublicAttrValue) this.instance).setFormat(value);
                return this;
            }

            public Builder clearFormat() {
                copyOnWrite();
                ((PublicAttrValue) this.instance).clearFormat();
                return this;
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public boolean hasStatus() {
                return ((PublicAttrValue) this.instance).hasStatus();
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public int getStatus() {
                return ((PublicAttrValue) this.instance).getStatus();
            }

            public Builder setStatus(int value) {
                copyOnWrite();
                ((PublicAttrValue) this.instance).setStatus(value);
                return this;
            }

            public Builder clearStatus() {
                copyOnWrite();
                ((PublicAttrValue) this.instance).clearStatus();
                return this;
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public boolean hasInt32Data() {
                return ((PublicAttrValue) this.instance).hasInt32Data();
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public int getInt32Data() {
                return ((PublicAttrValue) this.instance).getInt32Data();
            }

            public Builder setInt32Data(int value) {
                copyOnWrite();
                ((PublicAttrValue) this.instance).setInt32Data(value);
                return this;
            }

            public Builder clearInt32Data() {
                copyOnWrite();
                ((PublicAttrValue) this.instance).clearInt32Data();
                return this;
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public boolean hasDoubleData() {
                return ((PublicAttrValue) this.instance).hasDoubleData();
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public double getDoubleData() {
                return ((PublicAttrValue) this.instance).getDoubleData();
            }

            public Builder setDoubleData(double value) {
                copyOnWrite();
                ((PublicAttrValue) this.instance).setDoubleData(value);
                return this;
            }

            public Builder clearDoubleData() {
                copyOnWrite();
                ((PublicAttrValue) this.instance).clearDoubleData();
                return this;
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public boolean hasStringData() {
                return ((PublicAttrValue) this.instance).hasStringData();
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public String getStringData() {
                return ((PublicAttrValue) this.instance).getStringData();
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public ByteString getStringDataBytes() {
                return ((PublicAttrValue) this.instance).getStringDataBytes();
            }

            public Builder setStringData(String value) {
                copyOnWrite();
                ((PublicAttrValue) this.instance).setStringData(value);
                return this;
            }

            public Builder clearStringData() {
                copyOnWrite();
                ((PublicAttrValue) this.instance).clearStringData();
                return this;
            }

            public Builder setStringDataBytes(ByteString value) {
                copyOnWrite();
                ((PublicAttrValue) this.instance).setStringDataBytes(value);
                return this;
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public List<Double> getDoubleArrayDataList() {
                return Collections.unmodifiableList(((PublicAttrValue) this.instance).getDoubleArrayDataList());
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public int getDoubleArrayDataCount() {
                return ((PublicAttrValue) this.instance).getDoubleArrayDataCount();
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public double getDoubleArrayData(int index) {
                return ((PublicAttrValue) this.instance).getDoubleArrayData(index);
            }

            public Builder setDoubleArrayData(int index, double value) {
                copyOnWrite();
                ((PublicAttrValue) this.instance).setDoubleArrayData(index, value);
                return this;
            }

            public Builder addDoubleArrayData(double value) {
                copyOnWrite();
                ((PublicAttrValue) this.instance).addDoubleArrayData(value);
                return this;
            }

            public Builder addAllDoubleArrayData(Iterable<? extends Double> values) {
                copyOnWrite();
                ((PublicAttrValue) this.instance).addAllDoubleArrayData(values);
                return this;
            }

            public Builder clearDoubleArrayData() {
                copyOnWrite();
                ((PublicAttrValue) this.instance).clearDoubleArrayData();
                return this;
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public boolean hasLevel() {
                return ((PublicAttrValue) this.instance).hasLevel();
            }

            @Override // vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValueOrBuilder
            public int getLevel() {
                return ((PublicAttrValue) this.instance).getLevel();
            }

            public Builder setLevel(int value) {
                copyOnWrite();
                ((PublicAttrValue) this.instance).setLevel(value);
                return this;
            }

            public Builder clearLevel() {
                copyOnWrite();
                ((PublicAttrValue) this.instance).clearLevel();
                return this;
            }
        }

        /* JADX WARN: Incorrect condition in loop: B:49:0x009a */
        /* JADX WARN: Type inference failed for: r12v2, types: [com.google.protobuf.Internal$DoubleList] */
        @Override // com.google.protobuf.GeneratedMessageLite
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        protected final java.lang.Object dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke r15, java.lang.Object r16, java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 586
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: vendor.lge.hardware.automotive.vehicle.geely.V2_0.GeelyProto.PublicAttrValue.dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke, java.lang.Object, java.lang.Object):java.lang.Object");
        }

        static {
            DEFAULT_INSTANCE.makeImmutable();
        }

        public static PublicAttrValue getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<PublicAttrValue> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }
}
