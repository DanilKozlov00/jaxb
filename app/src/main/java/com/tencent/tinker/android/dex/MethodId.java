package com.tencent.tinker.android.dex;

import com.tencent.tinker.android.dex.TableOfContents;
import com.tencent.tinker.android.dex.util.CompareUtils;

/* JADX INFO: loaded from: classes.dex */
public final class MethodId extends TableOfContents.Section.Item<MethodId> {
    public int declaringClassIndex;
    public int nameIndex;
    public int protoIndex;

    public MethodId(int i, int i2, int i3, int i4) {
        super(i);
        this.declaringClassIndex = i2;
        this.protoIndex = i3;
        this.nameIndex = i4;
    }

    @Override // java.lang.Comparable
    public int compareTo(MethodId methodId) {
        if (this.declaringClassIndex != methodId.declaringClassIndex) {
            return CompareUtils.uCompare(this.declaringClassIndex, methodId.declaringClassIndex);
        }
        if (this.nameIndex != methodId.nameIndex) {
            return CompareUtils.uCompare(this.nameIndex, methodId.nameIndex);
        }
        return CompareUtils.uCompare(this.protoIndex, methodId.protoIndex);
    }

    @Override // com.tencent.tinker.android.dex.TableOfContents.Section.Item
    public int byteCountInDex() {
        return 8;
    }
}
