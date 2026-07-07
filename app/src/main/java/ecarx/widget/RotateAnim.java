package ecarx.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PaintFlagsDrawFilter;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.RemotableViewMethod;
import android.view.View;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.RemoteViews;
import com.ecarx.file_cut.FileUtil;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
@RemoteViews.RemoteView
public class RotateAnim extends RelativeLayout {
    private static final String b = "RotateAnim";
    private static BitmapFactory.Options i = new BitmapFactory.Options();
    RotateAnimation a;
    private int c;
    private Context d;
    private ImageView e;
    private int f;
    private int g;
    private Bitmap h;
    private float j;
    private float k;
    private RotateView l;
    private Matrix m;

    public RotateAnim(Context context) {
        super(context);
        this.c = FileUtil.c;
        this.f = 112;
        this.g = 112;
        this.m = new Matrix();
        a(context);
    }

    public RotateAnim(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = FileUtil.c;
        this.f = 112;
        this.g = 112;
        this.m = new Matrix();
        a(context);
    }

    public RotateAnim(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.c = FileUtil.c;
        this.f = 112;
        this.g = 112;
        this.m = new Matrix();
        a(context);
    }

    private void a(Context context) {
        this.d = context;
        this.l = new RotateView(this.d);
    }

    @RemotableViewMethod
    public void setImageViewResource(int i2) {
        this.h = a(i2);
    }

    protected Bitmap a(int i2) {
        Bitmap bitmapDecodeStream = null;
        if (this.d != null) {
            InputStream inputStreamOpenRawResource = this.d.getResources().openRawResource(i2);
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenRawResource, null, i);
            } finally {
                try {
                    inputStreamOpenRawResource.close();
                } catch (IOException e) {
                }
            }
        }
        return bitmapDecodeStream;
    }

    @RemotableViewMethod
    public void b(int i2) {
        this.l.b();
    }

    @RemotableViewMethod
    public void setLayoutParam(String str) {
        if (str != null) {
            String[] strArrSplit = str.split(":");
            if (strArrSplit.length == 2) {
                try {
                    int i2 = Integer.parseInt(strArrSplit[0]);
                    int i3 = Integer.parseInt(strArrSplit[1]);
                    this.f = i2;
                    this.g = i3;
                    addView(this.l, new RelativeLayout.LayoutParams(this.f, this.g));
                } catch (Exception e) {
                    addView(this.l, new RelativeLayout.LayoutParams(this.f, this.g));
                    Log.d(b, "parse setLayoutParam error !!!");
                }
            }
        }
    }

    @RemotableViewMethod
    public void setAnimationDuration(int i2) {
        this.c = i2;
    }

    @RemotableViewMethod
    public void c(int i2) {
        this.j = this.f / 2.0f;
        this.k = this.g / 2.0f;
        this.l.a();
    }

    class RotateView extends View {
        private int b;
        private PaintFlagsDrawFilter c;
        private RotateThread d;
        private Handler e;

        static /* synthetic */ int a(RotateView rotateView, int i) {
            int i2 = rotateView.b + i;
            rotateView.b = i2;
            return i2;
        }

        public RotateView(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.c = new PaintFlagsDrawFilter(0, 3);
            this.e = new Handler() { // from class: ecarx.widget.RotateAnim.RotateView.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    super.handleMessage(message);
                    RotateView.a(RotateView.this, 30);
                    RotateView.this.invalidate();
                }
            };
        }

        public RotateView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.c = new PaintFlagsDrawFilter(0, 3);
            this.e = new Handler() { // from class: ecarx.widget.RotateAnim.RotateView.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    super.handleMessage(message);
                    RotateView.a(RotateView.this, 30);
                    RotateView.this.invalidate();
                }
            };
        }

        public RotateView(Context context) {
            super(context);
            this.c = new PaintFlagsDrawFilter(0, 3);
            this.e = new Handler() { // from class: ecarx.widget.RotateAnim.RotateView.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    super.handleMessage(message);
                    RotateView.a(RotateView.this, 30);
                    RotateView.this.invalidate();
                }
            };
        }

        public void a() {
            this.b = 0;
            this.d = new RotateThread();
            this.d.start();
        }

        public void b() {
            if (this.d != null) {
                this.d.a();
                this.d = null;
            }
        }

        class RotateThread extends Thread {
            private boolean b = false;

            RotateThread() {
            }

            public void a() {
                this.b = true;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                while (true) {
                    RotateView.this.e.sendEmptyMessage(0);
                    if (!this.b) {
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            canvas.setDrawFilter(this.c);
            RotateAnim.this.m.setRotate(this.b, RotateAnim.this.j, RotateAnim.this.k);
            canvas.drawBitmap(RotateAnim.this.h, RotateAnim.this.m, null);
        }
    }
}
