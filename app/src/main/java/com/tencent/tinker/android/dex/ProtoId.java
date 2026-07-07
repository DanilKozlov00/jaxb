package com.tencent.tinker.android.dex;

import com.tencent.tinker.android.dex.TableOfContents;
import com.tencent.tinker.android.dex.util.CompareUtils;

/* JADX INFO: loaded from: classes.dex */
public final class ProtoId extends TableOfContents.Section.Item<ProtoId> {
    public int parametersOffset;
    public int returnTypeIndex;
    public int shortyIndex;

    public ProtoId(int i, int i2, int i3, int i4) {
        super(i);
        this.shortyIndex = i2;
        this.returnTypeIndex = i3;
        this.parametersOffset = i4;
    }

    @Override // java.lang.Comparable
    public int compareTo(ProtoId protoId) {
        int iUCompare = CompareUtils.uCompare(this.shortyIndex, protoId.shortyIndex);
        if (iUCompare == 0) {
            int iUCompare2 = CompareUtils.uCompare(this.returnTypeIndex, protoId.returnTypeIndex);
            return iUCompare2 == 0 ? CompareUtils.sCompare(this.parametersOffset, protoId.parametersOffset) : iUCompare2;
        }
        return iUCompare;
    }

    @Override // com.tencent.tinker.android.dex.TableOfContents.Section.Item
    public int byteCountInDex() {
        return 12;
    }
}
