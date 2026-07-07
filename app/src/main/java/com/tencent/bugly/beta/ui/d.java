package com.tencent.bugly.beta.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tencent.bugly.proguard.an;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class d implements ViewTreeObserver.OnPreDrawListener {
    final int a;
    final Object[] b;
    long c;
    StringBuilder d = new StringBuilder().append("loading");

    public d(int i, Object... objArr) {
        this.a = i;
        this.b = objArr;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        int i;
        int i2;
        try {
        } catch (Exception e) {
            if (!an.b(e)) {
                e.printStackTrace();
            }
        }
        switch (this.a) {
            case 1:
                h hVar = (h) this.b[0];
                TextView textView = (TextView) this.b[1];
                Bitmap bitmap = (Bitmap) this.b[2];
                int iIntValue = ((Integer) this.b[3]).intValue();
                int measuredWidth = textView.getMeasuredWidth();
                int i3 = (int) (0.42857142857142855d * ((double) measuredWidth));
                textView.setHeight(i3);
                if (hVar.u == null) {
                    if (iIntValue == 2) {
                        hVar.u = com.tencent.bugly.beta.global.a.a(bitmap, measuredWidth, i3, com.tencent.bugly.beta.global.a.a(com.tencent.bugly.beta.global.e.E.s, 6.0f));
                    } else {
                        hVar.u = com.tencent.bugly.beta.global.a.a(bitmap, measuredWidth, i3, com.tencent.bugly.beta.global.a.a(com.tencent.bugly.beta.global.e.E.s, 0.0f));
                    }
                    if (hVar.u != null) {
                        textView.setText("");
                        textView.setBackgroundDrawable(hVar.u);
                        textView.getViewTreeObserver().removeOnPreDrawListener(this);
                        return true;
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.c > 300) {
                    this.c = jCurrentTimeMillis;
                    if (this.d.length() > 9) {
                        this.d = new StringBuilder().append("loading");
                    } else {
                        this.d.append(".");
                    }
                    textView.setText(this.d.toString());
                }
                return true;
            case 2:
                if (((Integer) this.b[2]).intValue() > 0) {
                    int iIntValue2 = ((Integer) this.b[0]).intValue();
                    TextView textView2 = (TextView) this.b[1];
                    int measuredWidth2 = textView2.getMeasuredWidth();
                    int measuredHeight = textView2.getMeasuredHeight();
                    int i4 = (int) (com.tencent.bugly.beta.global.e.E.B.widthPixels * com.tencent.bugly.beta.global.e.E.B.heightPixels * 0.4f);
                    if (measuredWidth2 != 0 && measuredHeight != 0 && measuredWidth2 * measuredHeight <= i4) {
                        this.b[2] = 0;
                        Paint paint = new Paint();
                        paint.setStyle(Paint.Style.FILL);
                        paint.setAntiAlias(true);
                        if (iIntValue2 == 2) {
                            i2 = 8;
                            i = 7;
                        } else {
                            i = 0;
                            i2 = 0;
                        }
                        paint.setColor(-3355444);
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth2, measuredHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        RectF rectF = new RectF(0.0f, 0.0f, measuredWidth2, measuredHeight);
                        canvas.drawRoundRect(rectF, i2, i2, paint);
                        paint.setColor(-1);
                        canvas.drawRoundRect(new RectF(2.0f, 2.0f, measuredWidth2 - 2.0f, measuredHeight - 2.0f), i, i, paint);
                        paint.setColor(-3355444);
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(measuredWidth2, measuredHeight, Bitmap.Config.ARGB_8888);
                        new Canvas(bitmapCreateBitmap2).drawRoundRect(rectF, i2, i2, paint);
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap2);
                        textView2.setBackgroundDrawable(bitmapDrawable);
                        textView2.setOnTouchListener(new com.tencent.bugly.beta.global.c(1, bitmapDrawable2, bitmapDrawable));
                    }
                }
                return true;
            case 3:
                ViewGroup viewGroup = (ViewGroup) this.b[0];
                if (viewGroup.getMeasuredHeight() > com.tencent.bugly.beta.global.a.a((Context) this.b[1], 158.0f)) {
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    layoutParams.height = com.tencent.bugly.beta.global.a.a((Context) this.b[1], 200.0f);
                    viewGroup.setLayoutParams(layoutParams);
                }
                return true;
            default:
                return false;
        }
    }
}
