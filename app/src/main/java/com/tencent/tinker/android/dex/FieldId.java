package com.tencent.tinker.android.dex;

import com.tencent.tinker.android.dex.TableOfContents;
import com.tencent.tinker.android.dex.util.CompareUtils;

/* JADX INFO: loaded from: classes.dex */
public final class FieldId extends TableOfContents.Section.Item<FieldId> {
    public int declaringClassIndex;
    public int nameIndex;
    public int typeIndex;

    public FieldId(int i, int i2, int i3, int i4) {
        super(i);
        this.declaringClassIndex = i2;
        this.typeIndex = i3;
        this.nameIndex = i4;
    }

    @Override // java.lang.Comparable
    public int compareTo(FieldId fieldId) {
        if (this.declaringClassIndex != fieldId.declaringClassIndex) {
            return CompareUtils.uCompare(this.declaringClassIndex, fieldId.declaringClassIndex);
        }
        if (this.nameIndex != fieldId.nameIndex) {
            return CompareUtils.uCompare(this.nameIndex, fieldId.nameIndex);
        }
        return CompareUtils.uCompare(this.typeIndex, fieldId.typeIndex);
    }

    @Override // com.tencent.tinker.android.dex.TableOfContents.Section.Item
    public int byteCountInDex() {
        return 8;
    }
}
