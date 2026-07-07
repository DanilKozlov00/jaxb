package com.geely.car.factory;

import android.content.Context;
import android.hardware.radio.RadioManager;
import android.hardware.radio.RadioTuner;
import android.os.Handler;
import android.util.Log;
import com.lge.extendedradio.ExtendedRadioUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: classes.dex */
class RadioProcessor {
    private static final String TAG = "MPAT.Radio";
    private static RadioProcessor radioProcessor;
    private RadioManager.BandDescriptor mAmBandDescriptor;
    private Context mContext;
    private RadioManager.BandDescriptor mFmBandDescriptor;
    private ExtendedRadioUtils mLGRadioUtil;
    private RadioManager mRadioManager;
    private RadioTuner mRadioTuner;
    private boolean mbIsTuned = false;
    private int mChannel = 0;
    private final List<RadioManager.ModuleProperties> mModules = new ArrayList();
    private RadioTuner.Callback mInternalRadioTunerCallback = new RadioTuner.Callback() { // from class: com.geely.car.factory.RadioProcessor.1
        public void onProgramInfoChanged(RadioManager.ProgramInfo info) {
            super.onProgramInfoChanged(info);
            RadioProcessor.this.mChannel = info.getChannel();
            RadioProcessor.this.mbIsTuned = info.isTuned();
        }

        public void onProgramListChanged() {
            super.onProgramListChanged();
        }
    };

    private RadioProcessor() {
    }

    public static synchronized RadioProcessor getInstance() {
        if (radioProcessor == null) {
            radioProcessor = new RadioProcessor();
        }
        return radioProcessor;
    }

    public void initRadioProcessor(Context context) {
        this.mContext = context;
        this.mRadioManager = (RadioManager) this.mContext.getSystemService("broadcastradio");
        this.mRadioManager.listModules(this.mModules);
        if (this.mModules.size() <= 0) {
            Log.e(TAG, "initRadioProcessor() invalid module size");
        }
        OptionalInt index = this.mModules.stream().filter(new Predicate() { // from class: com.geely.car.factory.-$$Lambda$RadioProcessor$3Elstqq59VAPsVKF-ls55H67BDE
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((RadioManager.ModuleProperties) obj).getImplementor().contains("lg");
            }
        }).mapToInt(new ToIntFunction() { // from class: com.geely.car.factory.-$$Lambda$RadioProcessor$tUzObTDQT3gtr8yM02-pA9euIzo
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((RadioManager.ModuleProperties) obj).getId();
            }
        }).max();
        int moduleIdx = index.isPresent() ? index.getAsInt() : 0;
        this.mRadioTuner = this.mRadioManager.openTuner(moduleIdx, (RadioManager.BandConfig) null, true, this.mInternalRadioTunerCallback, (Handler) null);
        this.mLGRadioUtil = new ExtendedRadioUtils(this.mRadioTuner);
        for (RadioManager.FmBandDescriptor fmBandDescriptor : this.mModules.get(moduleIdx).getBands()) {
            if (fmBandDescriptor.getType() == 1) {
                this.mFmBandDescriptor = fmBandDescriptor;
            } else if (fmBandDescriptor.getType() == 0) {
                this.mAmBandDescriptor = (RadioManager.AmBandDescriptor) fmBandDescriptor;
            }
        }
    }

    public boolean getIsTuned() {
        return this.mbIsTuned;
    }

    public int getChannel() {
        return this.mChannel;
    }
}
