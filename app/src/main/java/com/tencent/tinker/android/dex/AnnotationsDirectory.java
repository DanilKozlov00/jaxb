package com.tencent.tinker.android.dex;

import com.tencent.tinker.android.dex.TableOfContents;
import com.tencent.tinker.android.dex.util.CompareUtils;

/* JADX INFO: loaded from: classes.dex */
public class AnnotationsDirectory extends TableOfContents.Section.Item<AnnotationsDirectory> {
    public int classAnnotationsOffset;
    public int[][] fieldAnnotations;
    public int[][] methodAnnotations;
    public int[][] parameterAnnotations;

    public AnnotationsDirectory(int i, int i2, int[][] iArr, int[][] iArr2, int[][] iArr3) {
        super(i);
        this.classAnnotationsOffset = i2;
        this.fieldAnnotations = iArr;
        this.methodAnnotations = iArr2;
        this.parameterAnnotations = iArr3;
    }

    @Override // java.lang.Comparable
    public int compareTo(AnnotationsDirectory annotationsDirectory) {
        if (this.classAnnotationsOffset != annotationsDirectory.classAnnotationsOffset) {
            return CompareUtils.uCompare(this.classAnnotationsOffset, annotationsDirectory.classAnnotationsOffset);
        }
        int length = this.fieldAnnotations.length;
        int length2 = this.methodAnnotations.length;
        int length3 = this.parameterAnnotations.length;
        int length4 = annotationsDirectory.fieldAnnotations.length;
        int length5 = annotationsDirectory.methodAnnotations.length;
        int length6 = annotationsDirectory.parameterAnnotations.length;
        if (length != length4) {
            return CompareUtils.sCompare(length, length4);
        }
        if (length2 != length5) {
            return CompareUtils.sCompare(length2, length5);
        }
        if (length3 != length6) {
            return CompareUtils.sCompare(length3, length6);
        }
        for (int i = 0; i < length; i++) {
            int i2 = this.fieldAnnotations[i][0];
            int i3 = this.fieldAnnotations[i][1];
            int i4 = annotationsDirectory.fieldAnnotations[i][0];
            int i5 = annotationsDirectory.fieldAnnotations[i][1];
            if (i2 != i4) {
                return CompareUtils.uCompare(i2, i4);
            }
            if (i3 != i5) {
                return CompareUtils.sCompare(i3, i5);
            }
        }
        for (int i6 = 0; i6 < length2; i6++) {
            int i7 = this.methodAnnotations[i6][0];
            int i8 = this.methodAnnotations[i6][1];
            int i9 = annotationsDirectory.methodAnnotations[i6][0];
            int i10 = annotationsDirectory.methodAnnotations[i6][1];
            if (i7 != i9) {
                return CompareUtils.uCompare(i7, i9);
            }
            if (i8 != i10) {
                return CompareUtils.sCompare(i8, i10);
            }
        }
        for (int i11 = 0; i11 < length3; i11++) {
            int i12 = this.parameterAnnotations[i11][0];
            int i13 = this.parameterAnnotations[i11][1];
            int i14 = annotationsDirectory.parameterAnnotations[i11][0];
            int i15 = annotationsDirectory.parameterAnnotations[i11][1];
            if (i12 != i14) {
                return CompareUtils.uCompare(i12, i14);
            }
            if (i13 != i15) {
                return CompareUtils.sCompare(i13, i15);
            }
        }
        return 0;
    }

    @Override // com.tencent.tinker.android.dex.TableOfContents.Section.Item
    public int byteCountInDex() {
        return (((this.fieldAnnotations.length + this.methodAnnotations.length + this.parameterAnnotations.length) * 2) + 4) * 4;
    }
}
