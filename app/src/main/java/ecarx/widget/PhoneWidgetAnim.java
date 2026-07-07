package ecarx.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.RemotableViewMethod;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.RemoteViews;
import android.widget.Scroller;
import android.widget.TextView;
import java.io.File;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
@RemoteViews.RemoteView
public class PhoneWidgetAnim extends RelativeLayout {
    private static final int K = 0;
    private static final int L = 200;
    private static final int M = 40;
    private static final int N = 0;
    private static final int O = 200;
    private static final int P = 40;
    private static final int ab = 140;
    private static final int al = 347120;
    private static final int am = 547120;
    private static final int an = 647120;
    private static final int ao = 747120;
    private static final int ap = 847120;
    public static final int b = 1;
    public static final int c = 2;
    private static final String f = "PhoneWidgetAnim";
    private static int n = 150;
    private static int o = 40;
    private static int p = 400;
    private static int q = 80;
    private static int r = 200;
    private static int s = p;
    private static int t = q;
    private static int y = 150;
    private static int z = 40;
    private ImageView A;
    private TextView B;
    private TextView C;
    private LinearLayout D;
    private boolean E;
    private int F;
    private float G;
    private float H;
    private TranslateAnimation I;
    private boolean J;
    private Bitmap Q;
    private String R;
    private String S;
    private String T;
    private String U;
    private RelativeLayout V;
    private ImageView W;
    boolean a;
    private ImageView aa;
    private LinearLayout ac;
    private int ad;
    private TimeRunnable ae;
    private int af;
    private int ag;
    private int ah;
    private int ai;
    private String aj;
    private Handler ak;
    Handler d;
    private Context e;
    private LinearLayout g;
    private LinearLayout h;
    private LinearLayout i;
    private Scroller j;
    private View k;
    private ImageView l;
    private ImageView m;
    private int u;
    private int v;
    private int w;
    private int x;

    static /* synthetic */ int t(PhoneWidgetAnim phoneWidgetAnim) {
        int i = phoneWidgetAnim.af;
        phoneWidgetAnim.af = i + 1;
        return i;
    }

    public PhoneWidgetAnim(Context context) {
        super(context);
        this.k = null;
        this.a = true;
        this.u = Color.parseColor("#ffffff");
        this.v = 21;
        this.w = Color.parseColor("#ffffff");
        this.x = 21;
        this.F = 0;
        this.J = false;
        this.ad = 1;
        this.d = new Handler() { // from class: ecarx.widget.PhoneWidgetAnim.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
            }
        };
        this.af = 0;
        this.ag = 0;
        this.ah = 0;
        this.ai = 0;
        this.aj = "";
        this.ak = new Handler() { // from class: ecarx.widget.PhoneWidgetAnim.3
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                PhoneWidgetAnim.t(PhoneWidgetAnim.this);
                if (PhoneWidgetAnim.this.af >= 60) {
                    PhoneWidgetAnim.this.ag = PhoneWidgetAnim.this.af % 60;
                    PhoneWidgetAnim.this.ah = PhoneWidgetAnim.this.af / 60;
                    if (PhoneWidgetAnim.this.ah >= 60) {
                        PhoneWidgetAnim.this.ah %= 60;
                        PhoneWidgetAnim.this.ai = (PhoneWidgetAnim.this.af / 60) / 60;
                    }
                } else {
                    PhoneWidgetAnim.this.ag = PhoneWidgetAnim.this.af;
                }
                if (PhoneWidgetAnim.this.ai == 0) {
                    PhoneWidgetAnim.this.aj = String.format("%02d:%02d", Integer.valueOf(PhoneWidgetAnim.this.ah), Integer.valueOf(PhoneWidgetAnim.this.ag));
                } else {
                    PhoneWidgetAnim.this.aj = String.format("%02d:%02d:%02d", Integer.valueOf(PhoneWidgetAnim.this.ai), Integer.valueOf(PhoneWidgetAnim.this.ah), Integer.valueOf(PhoneWidgetAnim.this.ag));
                }
                PhoneWidgetAnim.this.C.setText(PhoneWidgetAnim.this.aj);
            }
        };
        this.e = context;
        a(this.e);
    }

    public PhoneWidgetAnim(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = null;
        this.a = true;
        this.u = Color.parseColor("#ffffff");
        this.v = 21;
        this.w = Color.parseColor("#ffffff");
        this.x = 21;
        this.F = 0;
        this.J = false;
        this.ad = 1;
        this.d = new Handler() { // from class: ecarx.widget.PhoneWidgetAnim.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
            }
        };
        this.af = 0;
        this.ag = 0;
        this.ah = 0;
        this.ai = 0;
        this.aj = "";
        this.ak = new Handler() { // from class: ecarx.widget.PhoneWidgetAnim.3
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                PhoneWidgetAnim.t(PhoneWidgetAnim.this);
                if (PhoneWidgetAnim.this.af >= 60) {
                    PhoneWidgetAnim.this.ag = PhoneWidgetAnim.this.af % 60;
                    PhoneWidgetAnim.this.ah = PhoneWidgetAnim.this.af / 60;
                    if (PhoneWidgetAnim.this.ah >= 60) {
                        PhoneWidgetAnim.this.ah %= 60;
                        PhoneWidgetAnim.this.ai = (PhoneWidgetAnim.this.af / 60) / 60;
                    }
                } else {
                    PhoneWidgetAnim.this.ag = PhoneWidgetAnim.this.af;
                }
                if (PhoneWidgetAnim.this.ai == 0) {
                    PhoneWidgetAnim.this.aj = String.format("%02d:%02d", Integer.valueOf(PhoneWidgetAnim.this.ah), Integer.valueOf(PhoneWidgetAnim.this.ag));
                } else {
                    PhoneWidgetAnim.this.aj = String.format("%02d:%02d:%02d", Integer.valueOf(PhoneWidgetAnim.this.ai), Integer.valueOf(PhoneWidgetAnim.this.ah), Integer.valueOf(PhoneWidgetAnim.this.ag));
                }
                PhoneWidgetAnim.this.C.setText(PhoneWidgetAnim.this.aj);
            }
        };
        this.e = context;
        a(this.e);
    }

    public PhoneWidgetAnim(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = null;
        this.a = true;
        this.u = Color.parseColor("#ffffff");
        this.v = 21;
        this.w = Color.parseColor("#ffffff");
        this.x = 21;
        this.F = 0;
        this.J = false;
        this.ad = 1;
        this.d = new Handler() { // from class: ecarx.widget.PhoneWidgetAnim.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
            }
        };
        this.af = 0;
        this.ag = 0;
        this.ah = 0;
        this.ai = 0;
        this.aj = "";
        this.ak = new Handler() { // from class: ecarx.widget.PhoneWidgetAnim.3
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                PhoneWidgetAnim.t(PhoneWidgetAnim.this);
                if (PhoneWidgetAnim.this.af >= 60) {
                    PhoneWidgetAnim.this.ag = PhoneWidgetAnim.this.af % 60;
                    PhoneWidgetAnim.this.ah = PhoneWidgetAnim.this.af / 60;
                    if (PhoneWidgetAnim.this.ah >= 60) {
                        PhoneWidgetAnim.this.ah %= 60;
                        PhoneWidgetAnim.this.ai = (PhoneWidgetAnim.this.af / 60) / 60;
                    }
                } else {
                    PhoneWidgetAnim.this.ag = PhoneWidgetAnim.this.af;
                }
                if (PhoneWidgetAnim.this.ai == 0) {
                    PhoneWidgetAnim.this.aj = String.format("%02d:%02d", Integer.valueOf(PhoneWidgetAnim.this.ah), Integer.valueOf(PhoneWidgetAnim.this.ag));
                } else {
                    PhoneWidgetAnim.this.aj = String.format("%02d:%02d:%02d", Integer.valueOf(PhoneWidgetAnim.this.ai), Integer.valueOf(PhoneWidgetAnim.this.ah), Integer.valueOf(PhoneWidgetAnim.this.ag));
                }
                PhoneWidgetAnim.this.C.setText(PhoneWidgetAnim.this.aj);
            }
        };
        this.e = context;
        a(this.e);
    }

    @RemotableViewMethod
    public void setLayoutParam(String str) {
        if (str != null) {
            String[] strArrSplit = str.split(":");
            if (strArrSplit.length == 6) {
                try {
                    int i = Integer.parseInt(strArrSplit[0]);
                    int i2 = Integer.parseInt(strArrSplit[1]);
                    int i3 = Integer.parseInt(strArrSplit[2]);
                    int i4 = Integer.parseInt(strArrSplit[3]);
                    int i5 = Integer.parseInt(strArrSplit[4]);
                    int i6 = Integer.parseInt(strArrSplit[5]);
                    p = i;
                    q = i2;
                    n = i3;
                    o = i4;
                    y = i5;
                    z = i6;
                    r = 200;
                    s = p;
                    t = q;
                    a();
                } catch (Exception e) {
                    a();
                    Log.d(f, "parse setLayoutParam error !!!");
                }
            }
        }
    }

    @RemotableViewMethod
    public void setAcceptImageViewResource(int i) {
        this.l.setBackgroundResource(i);
    }

    @RemotableViewMethod
    public void setHangupImageViewResource(int i) {
        this.m.setBackgroundResource(i);
    }

    @RemotableViewMethod
    public void setAcceptImageViewBitmap(int i) {
        this.l.setBackgroundResource(i);
    }

    @RemotableViewMethod
    public void setAcceptImageViewBitmap(Bitmap bitmap) {
        this.l.setImageBitmap(bitmap);
    }

    @RemotableViewMethod
    public void setHangupImageViewBitmap(Bitmap bitmap) {
        this.m.setImageBitmap(bitmap);
    }

    @RemotableViewMethod
    public void setCallNameText(String str) {
        this.B.setText(str);
    }

    @RemotableViewMethod
    public void setTipInfo(String str) {
        this.C.setText(str);
    }

    @RemotableViewMethod
    public void setAvatarImageViewResource(int i) {
        this.A.setBackgroundResource(i);
    }

    @RemotableViewMethod
    public void setAvatarImageViewBitmap(Bitmap bitmap) {
        this.Q = bitmap;
        if (this.ad == 2) {
            this.A.setImageBitmap(a(an, this.Q, 20));
        } else {
            this.A.setImageBitmap(bitmap);
        }
    }

    @RemotableViewMethod
    public void setCallNameTextColor(int i) {
        this.B.setTextColor(i);
    }

    @RemotableViewMethod
    public void setCallNameTextSize(int i) {
        this.B.setTextSize(i);
    }

    @RemotableViewMethod
    public void setTipInfoTextColor(int i) {
        this.C.setTextColor(i);
    }

    @RemotableViewMethod
    public void setTipInfoTextSize(int i) {
        this.C.setTextSize(i);
    }

    @RemotableViewMethod
    public void setLeftTopImageViewResId(int i) {
        this.W.setImageResource(i);
    }

    @RemotableViewMethod
    public void setRightTopImageViewResId(int i) {
        this.aa.setImageResource(i);
    }

    @RemotableViewMethod
    public void setLeftTopImageViewResId(Bitmap bitmap) {
        this.W.setImageBitmap(bitmap);
    }

    @RemotableViewMethod
    public void setRightTopImageViewResId(Bitmap bitmap) {
        this.aa.setImageBitmap(bitmap);
    }

    @RemotableViewMethod
    public void setAcceptBroadcastIntent(String str) {
        this.R = str;
    }

    @RemotableViewMethod
    public void setHangupBroadcastIntent(String str) {
        this.S = str;
    }

    @RemotableViewMethod
    public void setLocalPhoneComponent(String str) {
        Log.d(f, "setLocalPhoneComponent:" + str);
        String[] strArrSplit = str.split("/");
        this.T = strArrSplit[0];
        this.U = strArrSplit[1];
    }

    @RemotableViewMethod
    public void setBTPhoneComponent(String str) {
        Log.d(f, "setBTPhoneComponent:" + str);
        String[] strArrSplit = str.split("/");
        this.T = strArrSplit[0];
        this.U = strArrSplit[1];
    }

    @RemotableViewMethod
    public void a(int i) {
        this.E = false;
        this.C.setText("00:00");
        if (this.ad == 2) {
            this.A.setImageBitmap(a(an, this.Q, 20));
        } else {
            this.J = true;
            this.i.layout(140, 0, 0, 0);
            this.A.setImageBitmap(this.Q);
            this.W.setVisibility(0);
            this.l.setVisibility(0);
        }
        this.i.setVisibility(0);
        this.g.setVisibility(0);
        this.h.setVisibility(0);
        this.aa.setVisibility(0);
        if (this.g.getScrollX() == (-r)) {
            this.g.scrollBy(r, 0);
        }
        if (this.h.getScrollX() == r) {
            this.h.scrollBy(-r, 0);
        }
    }

    @RemotableViewMethod
    public void b(int i) {
        Log.d(f, "startCountTime");
        this.af = 0;
        this.C.setText("00:00");
        if (this.ae != null) {
            this.ae.a();
        }
        this.ae = new TimeRunnable();
        new Thread(this.ae).start();
    }

    @RemotableViewMethod
    public void setAvatarImageViewUri(String str) {
        Uri uri;
        try {
            if (a(str) && (uri = Uri.parse(str)) != null) {
                this.A.setImageURI(uri);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @RemotableViewMethod
    public void setMode(int i) {
        this.ad = i;
        if (2 == i) {
            this.J = true;
            this.l.setVisibility(8);
            this.W.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.i.getLayoutParams();
            layoutParams.leftMargin = 0;
            this.i.setLayoutParams(layoutParams);
            this.i.layout(0, 0, 0, 0);
        }
    }

    private void a(Context context) {
        Log.d(f, "init phonewidget view ======");
        this.j = new Scroller(this.e);
        this.V = new RelativeLayout(this.e);
        addView(this.V);
        this.W = new ImageView(this.e);
        new RelativeLayout.LayoutParams(-2, -2);
        addView(this.W);
        this.aa = new ImageView(this.e);
        new RelativeLayout.LayoutParams(-2, -2);
        addView(this.aa);
        this.g = new MyLinearLayout(this.e);
        this.h = new MyLinearLayout(this.e);
        this.i = new LinearLayout(this.e);
        this.i.setOrientation(0);
        this.i.setGravity(16);
        this.A = new ImageView(this.e);
        this.A.setOnClickListener(new View.OnClickListener() { // from class: ecarx.widget.PhoneWidgetAnim.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    if (PhoneWidgetAnim.this.U != null && PhoneWidgetAnim.this.T != null) {
                        Intent intent = new Intent("android.intent.action.MAIN");
                        intent.setComponent(new ComponentName(PhoneWidgetAnim.this.T, PhoneWidgetAnim.this.U));
                        intent.addFlags(268435456);
                        PhoneWidgetAnim.this.e.startActivity(intent);
                        Log.d(PhoneWidgetAnim.f, "imageView Onclick:" + PhoneWidgetAnim.this.T + "/" + PhoneWidgetAnim.this.U);
                    } else {
                        Log.d(PhoneWidgetAnim.f, "phoneClassName or phonePackageName is null !!!");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        this.V.addView(this.i, new RelativeLayout.LayoutParams(-2, -1));
        this.V.addView(this.g);
        this.V.addView(this.h);
        this.i.addView(this.A);
        this.ac = new LinearLayout(this.e);
        this.ac.setOrientation(1);
        this.i.addView(this.ac, new LinearLayout.LayoutParams(-2, -1));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.B = new TextView(this.e);
        this.B.setTextColor(this.u);
        this.B.setTextSize(this.v);
        this.B.setText("aaaaa");
        this.ac.addView(this.B, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        this.C = new TextView(this.e);
        this.C.setText("00:00");
        this.C.setTextColor(this.w);
        this.C.setTextSize(this.x);
        this.ac.addView(this.C, layoutParams2);
        this.l = new ImageView(this.e);
        this.g.addView(this.l);
        this.m = new ImageView(this.e);
        this.h.addView(this.m);
    }

    public void a() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.V.getLayoutParams();
        layoutParams.width = p;
        layoutParams.height = q;
        this.V.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.i.getLayoutParams();
        layoutParams2.width = s - 140;
        layoutParams2.height = t;
        layoutParams2.leftMargin = 140;
        layoutParams2.topMargin = (q - z) / 2;
        this.i.setLayoutParams(layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.ac.getLayoutParams();
        layoutParams3.height = t;
        layoutParams3.gravity = 16;
        this.ac.setLayoutParams(layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.aa.getLayoutParams();
        layoutParams4.leftMargin = p - 40;
        layoutParams4.height = q;
        this.aa.setLayoutParams(layoutParams4);
        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.W.getLayoutParams();
        layoutParams5.height = q;
        this.W.setLayoutParams(layoutParams5);
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) this.g.getLayoutParams();
        layoutParams6.width = p - 60;
        layoutParams6.height = t;
        layoutParams6.leftMargin = 30;
        this.g.setLayoutParams(layoutParams6);
        RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams7.width = p - 60;
        layoutParams7.height = t;
        layoutParams7.leftMargin = 30;
        this.h.setLayoutParams(layoutParams7);
        LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) this.A.getLayoutParams();
        layoutParams8.width = y;
        layoutParams8.height = z;
        this.A.setLayoutParams(layoutParams8);
        LinearLayout.LayoutParams layoutParams9 = (LinearLayout.LayoutParams) this.B.getLayoutParams();
        layoutParams9.width = ((s - y) - 140) - 10;
        layoutParams9.height = -2;
        layoutParams9.leftMargin = 10;
        layoutParams9.topMargin = 10;
        this.B.setLayoutParams(layoutParams9);
        LinearLayout.LayoutParams layoutParams10 = (LinearLayout.LayoutParams) this.C.getLayoutParams();
        layoutParams10.width = ((s - y) - 140) - 10;
        layoutParams10.height = -2;
        layoutParams10.leftMargin = 10;
        this.C.setLayoutParams(layoutParams10);
        LinearLayout.LayoutParams layoutParams11 = (LinearLayout.LayoutParams) this.l.getLayoutParams();
        layoutParams11.width = n;
        layoutParams11.height = o;
        layoutParams11.leftMargin = -238;
        this.l.setLayoutParams(layoutParams11);
        LinearLayout.LayoutParams layoutParams12 = (LinearLayout.LayoutParams) this.m.getLayoutParams();
        layoutParams12.width = n;
        layoutParams12.height = o;
        layoutParams12.leftMargin = 298;
        this.m.setLayoutParams(layoutParams12);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float x = motionEvent.getX();
        switch (action) {
            case 0:
                this.E = false;
                Log.d(f, "ACTION_DOWNACTION_DOWNACTION_DOWNACTION_DOWNACTION_DOWN");
                if (this.j != null && !this.j.isFinished()) {
                    this.j.abortAnimation();
                }
                this.G = x;
                if (x <= n && x >= 0.0f && this.g != null && this.g.getVisibility() == 0) {
                    this.D = this.g;
                    this.F = this.D.getScrollX();
                    this.V.bringChildToFront(this.D);
                } else if (x >= r && x <= p && this.h != null && this.h.getVisibility() == 0) {
                    this.D = this.h;
                    this.F = this.D.getScrollX();
                    this.V.bringChildToFront(this.D);
                } else {
                    this.D = null;
                }
                return true;
            case 1:
                this.E = true;
                if (this.D != null) {
                    if (this.D == this.g) {
                        Log.d(f, "ACTION_UP============getScrollX()=" + this.D.getScrollX() + " mLastdeltaX=" + this.H + " x=" + x + " deltaX=" + ((int) (this.G - x)));
                        if (this.D.getScrollX() < 0) {
                            if (this.F - this.D.getScrollX() > 40) {
                                this.j.startScroll(this.D.getScrollX(), 0, (-200) - this.D.getScrollX(), 0, 500);
                            } else {
                                this.j.startScroll(this.D.getScrollX(), 0, Math.abs(this.D.getScrollX()), 0, 500);
                            }
                        } else {
                            this.j.startScroll(this.D.getScrollX(), 0, -Math.abs(this.D.getScrollX()), 0, 500);
                        }
                    } else if (this.D == this.h) {
                        if (this.D.getScrollX() > 0 && this.D.getScrollX() - this.F > 40) {
                            this.j.startScroll(this.D.getScrollX(), 0, 200 - this.D.getScrollX(), 0, 500);
                        } else {
                            this.j.startScroll(this.D.getScrollX(), 0, -this.D.getScrollX(), 0, 500);
                        }
                    }
                    this.D.invalidate();
                }
                return true;
            case 2:
                if (this.D != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    int i = (int) (this.G - x);
                    this.G = x;
                    this.H = i;
                    if (i < 0) {
                        int scrollX = this.D.getScrollX() - Math.abs(i);
                        if (this.D == this.g) {
                            if (scrollX > -200) {
                                this.D.scrollBy(-Math.abs(i), 0);
                            } else {
                                int scrollX2 = (-200) - this.D.getScrollX();
                                if (scrollX2 < 0 && this.D.getScrollX() >= -200) {
                                    this.D.scrollBy(scrollX2, 0);
                                }
                            }
                        } else if (this.D == this.h) {
                            if (scrollX > 0) {
                                this.D.scrollBy(-Math.abs(i), 0);
                            } else {
                                int scrollX3 = 0 - this.D.getScrollX();
                                if (scrollX3 < 0 && this.D.getScrollX() >= 0) {
                                    this.D.scrollBy(scrollX3, 0);
                                }
                            }
                        }
                    } else {
                        int scrollX4 = this.D.getScrollX() + Math.abs(i);
                        if (this.D == this.g) {
                            if (scrollX4 < 0) {
                                this.D.scrollBy(Math.abs(i), 0);
                            } else {
                                int scrollX5 = 0 - this.D.getScrollX();
                                if (scrollX5 > 0 && this.D.getScrollX() <= 0) {
                                    this.D.scrollBy(scrollX5, 0);
                                }
                            }
                        } else if (this.D == this.h) {
                            if (scrollX4 < 200) {
                                this.D.scrollBy(Math.abs(i), 0);
                            } else {
                                int scrollX6 = 200 - this.D.getScrollX();
                                if (scrollX6 > 0 && this.D.getScrollX() <= 200) {
                                    this.D.scrollBy(scrollX6, 0);
                                }
                            }
                        }
                    }
                }
                return true;
            default:
                return true;
        }
    }

    class MyLinearLayout extends LinearLayout {
        public MyLinearLayout(Context context) {
            super(context);
        }

        @Override // android.view.View
        public void computeScroll() {
            if (PhoneWidgetAnim.this.D == this) {
                if (PhoneWidgetAnim.this.j.computeScrollOffset()) {
                    scrollTo(PhoneWidgetAnim.this.j.getCurrX(), 0);
                    getChildAt(0).invalidate();
                    return;
                }
                if ((PhoneWidgetAnim.this.j.getCurrX() == 200 || PhoneWidgetAnim.this.j.getCurrX() == -200) && PhoneWidgetAnim.this.E) {
                    if (this == PhoneWidgetAnim.this.g) {
                        PhoneWidgetAnim.this.g.setVisibility(8);
                        PhoneWidgetAnim.this.W.setVisibility(8);
                        PhoneWidgetAnim.this.I = new TranslateAnimation(1, 0.0f, 1, -PhoneWidgetAnim.this.a(140.0f, PhoneWidgetAnim.s - 140, 6), 1, 0.0f, 1, 0.0f);
                        PhoneWidgetAnim.this.I.setAnimationListener(new Animation.AnimationListener() { // from class: ecarx.widget.PhoneWidgetAnim.MyLinearLayout.1
                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationEnd(Animation animation) {
                                PhoneWidgetAnim.this.J = true;
                                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) PhoneWidgetAnim.this.i.getLayoutParams();
                                layoutParams.leftMargin = 0;
                                PhoneWidgetAnim.this.i.setLayoutParams(layoutParams);
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationRepeat(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationStart(Animation animation) {
                                if (PhoneWidgetAnim.this.Q != null) {
                                    PhoneWidgetAnim.this.A.setImageBitmap(PhoneWidgetAnim.a(PhoneWidgetAnim.an, PhoneWidgetAnim.this.Q, 20));
                                }
                            }
                        });
                        PhoneWidgetAnim.this.I.setDuration(500L);
                        PhoneWidgetAnim.this.i.startAnimation(PhoneWidgetAnim.this.I);
                        this.mContext.sendBroadcast(new Intent(PhoneWidgetAnim.this.R));
                        return;
                    }
                    if (this == PhoneWidgetAnim.this.h) {
                        if (!PhoneWidgetAnim.this.J) {
                            PhoneWidgetAnim.this.i.setVisibility(8);
                        } else {
                            PhoneWidgetAnim.this.I = new TranslateAnimation(1, -PhoneWidgetAnim.this.a(140.0f, PhoneWidgetAnim.s - 140, 6), 1, PhoneWidgetAnim.this.a(PhoneWidgetAnim.n, PhoneWidgetAnim.s - 140, 6), 1, 0.0f, 1, 0.0f);
                            PhoneWidgetAnim.this.I.setAnimationListener(new Animation.AnimationListener() { // from class: ecarx.widget.PhoneWidgetAnim.MyLinearLayout.2
                                @Override // android.view.animation.Animation.AnimationListener
                                public void onAnimationEnd(Animation animation) {
                                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) PhoneWidgetAnim.this.i.getLayoutParams();
                                    if (PhoneWidgetAnim.this.ad == 2) {
                                        layoutParams.leftMargin = 0;
                                    } else {
                                        layoutParams.leftMargin = 140;
                                    }
                                    PhoneWidgetAnim.this.i.setLayoutParams(layoutParams);
                                    PhoneWidgetAnim.this.i.invalidate();
                                    PhoneWidgetAnim.this.J = false;
                                    PhoneWidgetAnim.this.c(0);
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public void onAnimationRepeat(Animation animation) {
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public void onAnimationStart(Animation animation) {
                                }
                            });
                            PhoneWidgetAnim.this.I.setDuration(300L);
                            PhoneWidgetAnim.this.i.startAnimation(PhoneWidgetAnim.this.I);
                        }
                        PhoneWidgetAnim.this.g.setVisibility(8);
                        PhoneWidgetAnim.this.W.setVisibility(8);
                        PhoneWidgetAnim.this.h.setVisibility(8);
                        PhoneWidgetAnim.this.aa.setVisibility(8);
                        this.mContext.sendBroadcast(new Intent(PhoneWidgetAnim.this.S));
                    }
                }
            }
        }
    }

    @RemotableViewMethod
    public void c(int i) {
        Log.d(f, "stopCountTime");
        if (this.ae != null) {
            this.ae.a();
            this.ae = null;
        }
    }

    class TimeRunnable implements Runnable {
        private int b = 0;
        private boolean c = false;

        public TimeRunnable() {
        }

        public void a() {
            this.c = true;
            this.b = 0;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!this.c) {
                PhoneWidgetAnim.this.ak.sendEmptyMessage(0);
                try {
                    Thread.sleep(980L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    class ContentLinearLayout extends LinearLayout {
        public ContentLinearLayout(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            Log.d("ContentLinearLayout", "contentview dispatchDraw");
            super.dispatchDraw(canvas);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float a(float f2, float f3, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("The scale must be a positive integer or zero");
        }
        return new BigDecimal(Float.toString(f2)).divide(new BigDecimal(Float.toString(f3)), i, 4).floatValue();
    }

    private boolean a(String str) {
        return new File(str).exists();
    }

    public static Bitmap a(int i, Bitmap bitmap, int i2) {
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawARGB(0, 0, 0, 0);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            if (am == i) {
                c(canvas, paint, i2, width, height);
            } else if (an == i) {
                a(canvas, paint, i2, width, height);
            } else if (ao == i) {
                b(canvas, paint, i2, width, height);
            } else if (ap == i) {
                d(canvas, paint, i2, width, height);
            } else {
                e(canvas, paint, i2, width, height);
            }
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            Rect rect = new Rect(0, 0, width, height);
            canvas.drawBitmap(bitmap, rect, rect, paint);
            bitmap = bitmapCreateBitmap;
            return bitmap;
        } catch (Exception e) {
            return bitmap;
        }
    }

    private static void a(Canvas canvas, Paint paint, int i, int i2, int i3) {
        canvas.drawRect(new Rect(i, 0, i2, i3), paint);
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, i * 2, i3), i, i, paint);
    }

    private static void b(Canvas canvas, Paint paint, int i, int i2, int i3) {
        canvas.drawRect(new Rect(0, 0, i2 - i, i3), paint);
        canvas.drawRoundRect(new RectF(i2 - (i * 2), 0.0f, i2, i3), i, i, paint);
    }

    private static void c(Canvas canvas, Paint paint, int i, int i2, int i3) {
        canvas.drawRect(new Rect(0, i, i2, i3), paint);
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, i2, i * 2), i, i, paint);
    }

    private static void d(Canvas canvas, Paint paint, int i, int i2, int i3) {
        canvas.drawRect(new Rect(0, 0, i2, i3 - i), paint);
        canvas.drawRoundRect(new RectF(0.0f, i3 - (i * 2), i2, i3), i, i, paint);
    }

    private static void e(Canvas canvas, Paint paint, int i, int i2, int i3) {
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, i2, i3), i, i, paint);
    }
}
