package com.tencent.tinker.android.dex;

import com.tencent.tinker.android.dex.TableOfContents;
import com.tencent.tinker.android.dex.util.CompareUtils;

/* JADX INFO: loaded from: classes.dex */
public final class ClassDef extends TableOfContents.Section.Item<ClassDef> {
    public static final int NO_INDEX = -1;
    public static final int NO_OFFSET = 0;
    public int accessFlags;
    public int annotationsOffset;
    public int classDataOffset;
    public int interfacesOffset;
    public int sourceFileIndex;
    public int staticValuesOffset;
    public int supertypeIndex;
    public int typeIndex;

    public ClassDef(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        super(i);
        this.typeIndex = i2;
        this.accessFlags = i3;
        this.supertypeIndex = i4;
        this.interfacesOffset = i5;
        this.sourceFileIndex = i6;
        this.annotationsOffset = i7;
        this.classDataOffset = i8;
        this.staticValuesOffset = i9;
    }

    @Override // java.lang.Comparable
    public int compareTo(ClassDef classDef) {
        int iUCompare = CompareUtils.uCompare(this.typeIndex, classDef.typeIndex);
        if (iUCompare == 0) {
            int iSCompare = CompareUtils.sCompare(this.accessFlags, classDef.accessFlags);
            if (iSCompare == 0) {
                int iUCompare2 = CompareUtils.uCompare(this.supertypeIndex, classDef.supertypeIndex);
                if (iUCompare2 == 0) {
                    int iSCompare2 = CompareUtils.sCompare(this.interfacesOffset, classDef.interfacesOffset);
                    if (iSCompare2 == 0) {
                        int iUCompare3 = CompareUtils.uCompare(this.sourceFileIndex, classDef.sourceFileIndex);
                        if (iUCompare3 == 0) {
                            int iSCompare3 = CompareUtils.sCompare(this.annotationsOffset, classDef.annotationsOffset);
                            if (iSCompare3 == 0) {
                                int iSCompare4 = CompareUtils.sCompare(this.classDataOffset, classDef.classDataOffset);
                                return iSCompare4 == 0 ? CompareUtils.sCompare(this.staticValuesOffset, classDef.staticValuesOffset) : iSCompare4;
                            }
                            return iSCompare3;
                        }
                        return iUCompare3;
                    }
                    return iSCompare2;
                }
                return iUCompare2;
            }
            return iSCompare;
        }
        return iUCompare;
    }

    @Override // com.tencent.tinker.android.dex.TableOfContents.Section.Item
    public int byteCountInDex() {
        return 32;
    }
}
