package com.tencent.tinker.commons.dexpatcher.algorithms.patch;

import com.tencent.tinker.android.dex.Dex;
import com.tencent.tinker.android.dex.TableOfContents;
import com.tencent.tinker.android.dex.io.DexDataBuffer;
import com.tencent.tinker.commons.dexpatcher.struct.DexPatchFile;
import com.tencent.tinker.commons.dexpatcher.util.AbstractIndexMap;
import com.tencent.tinker.commons.dexpatcher.util.SparseIndexMap;
import java.lang.Comparable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class DexSectionPatchAlgorithm<T extends Comparable<T>> {
    protected final Dex oldDex;
    private final SparseIndexMap oldToPatchedIndexMap;
    protected final DexPatchFile patchFile;

    protected abstract int getItemSize(T t);

    protected abstract TableOfContents.Section getTocSection(Dex dex);

    protected abstract T nextItem(DexDataBuffer dexDataBuffer);

    protected abstract int writePatchedItem(T t);

    public DexSectionPatchAlgorithm(DexPatchFile dexPatchFile, Dex dex, SparseIndexMap sparseIndexMap) {
        this.patchFile = dexPatchFile;
        this.oldDex = dex;
        this.oldToPatchedIndexMap = sparseIndexMap;
    }

    protected T adjustItem(AbstractIndexMap abstractIndexMap, T t) {
        return t;
    }

    protected void updateIndexOrOffset(SparseIndexMap sparseIndexMap, int i, int i2, int i3, int i4) {
    }

    protected void markDeletedIndexOrOffset(SparseIndexMap sparseIndexMap, int i, int i2) {
    }

    private int[] readDeltaIndiciesOrOffsets(int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int sleb128 = this.patchFile.getBuffer().readSleb128() + i3;
            iArr[i2] = sleb128;
            i2++;
            i3 = sleb128;
        }
        return iArr;
    }

    private int getItemOffsetOrIndex(int i, T t) {
        if (t instanceof TableOfContents.Section.Item) {
            return ((TableOfContents.Section.Item) t).off;
        }
        return i;
    }

    public void execute() {
        int[] deltaIndiciesOrOffsets = readDeltaIndiciesOrOffsets(this.patchFile.getBuffer().readUleb128());
        int[] deltaIndiciesOrOffsets2 = readDeltaIndiciesOrOffsets(this.patchFile.getBuffer().readUleb128());
        int[] deltaIndiciesOrOffsets3 = readDeltaIndiciesOrOffsets(this.patchFile.getBuffer().readUleb128());
        TableOfContents.Section tocSection = getTocSection(this.oldDex);
        Dex.Section sectionOpenSection = null;
        int i = 0;
        if (tocSection.exists()) {
            sectionOpenSection = this.oldDex.openSection(tocSection);
            i = tocSection.size;
        }
        doFullPatch(sectionOpenSection, i, deltaIndiciesOrOffsets, deltaIndiciesOrOffsets2, deltaIndiciesOrOffsets3);
    }

    private void doFullPatch(Dex.Section section, int i, int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        int length2 = iArr2.length;
        int length3 = iArr3.length;
        int i2 = (i + length2) - length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i3 >= i && i4 >= i2) {
                break;
            }
            if (i6 < length2 && iArr2[i6] == i4) {
                writePatchedItem(nextItem(this.patchFile.getBuffer()));
                i4++;
                i6++;
            } else if (i5 < length3 && iArr3[i5] == i4) {
                writePatchedItem(nextItem(this.patchFile.getBuffer()));
                i4++;
                i5++;
            } else if (Arrays.binarySearch(iArr, i3) >= 0) {
                markDeletedIndexOrOffset(this.oldToPatchedIndexMap, i3, getItemOffsetOrIndex(i3, nextItem(section)));
                i3++;
                i7++;
            } else if (Arrays.binarySearch(iArr3, i3) >= 0) {
                markDeletedIndexOrOffset(this.oldToPatchedIndexMap, i3, getItemOffsetOrIndex(i3, nextItem(section)));
                i3++;
            } else if (i3 < i) {
                Comparable comparableAdjustItem = adjustItem(this.oldToPatchedIndexMap, nextItem(section));
                updateIndexOrOffset(this.oldToPatchedIndexMap, i3, getItemOffsetOrIndex(i3, comparableAdjustItem), i4, writePatchedItem(comparableAdjustItem));
                i3++;
                i4++;
            }
        }
        if (i6 != length2 || i7 != length || i5 != length3) {
            throw new IllegalStateException(String.format("bad patch operation sequence. addCounter: %d, addCount: %d, delCounter: %d, delCount: %d, replaceCounter: %d, replaceCount:%d", Integer.valueOf(i6), Integer.valueOf(length2), Integer.valueOf(i7), Integer.valueOf(length), Integer.valueOf(i5), Integer.valueOf(length3)));
        }
    }
}
