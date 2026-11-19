package ui;

import a.f;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.ProxyProperties;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import app.App;
import com.syu.ms.R;
import o1.j0;
import o1.m;
import o1.q0;
import o1.r0;
import y0.h;

/* JADX INFO: loaded from: classes2.dex */
public class c extends ui.b.a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PopupWindow f17565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f17566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f17567d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f17572i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f17573j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f17574k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f17575l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f17576m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f17577n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17568e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17569f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17570g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17571h = 255;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f17578o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f17579p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f17580q = new RunnableC0117c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f17581r = "ui/guesture/";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f17582s = 216;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f17583t = 214;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f17584u = 40;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f17585v = 20;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f17586w = 174;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f17587x = 4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f17588y = 216;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f17589z = 214;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f17565b == null) {
                PopupWindow popupWindow = c.this.f17565b = new PopupWindow(App.c());
                popupWindow.setWidth(-2);
                popupWindow.setHeight(-2);
                popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                popupWindow.setContentView(c.this.new d(App.c()));
                c.this.f17565b.setAnimationStyle(R.style.AnimScale);
            }
            a.e.b(c.this.f17565b);
            if (f.s().getWindowToken() == null) {
                m.a().postDelayed(this, 1L);
                return;
            }
            if (!q0.v()) {
                h.R(1);
                c.this.f17565b.showAtLocation(f.s(), 17, 0, 214 - (f.i() >> 1));
            } else if (u0.b.k2) {
                h.R(1);
                c.this.f17565b.showAtLocation(f.s(), 48, 0, 0);
            }
            c.this.A();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f17566c.invalidate();
            c.this.A();
        }
    }

    /* JADX INFO: renamed from: ui.c$c, reason: collision with other inner class name */
    public class RunnableC0117c implements Runnable {
        public RunnableC0117c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f17577n = null;
            c.this.f17572i = null;
            c.this.f17573j = null;
            c.this.f17574k = null;
            c.this.f17575l = null;
            c.this.f17576m = null;
            c.this.f17577n = null;
            c.this.f17565b.dismiss();
        }
    }

    public class d extends ViewGroup {
        public d(Context context) {
            super(context);
            h(context);
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            super.draw(canvas);
            canvas.drawColor(33619712);
        }

        public final void h(Context context) {
            c.this.f17567d = new View(context);
            c.this.f17567d.layout(0, 0, 216, 214);
            addView(c.this.f17567d);
            c cVar = c.this;
            cVar.f17566c = cVar.new e(context);
            c.this.f17566c.layout(0, 0, 216, 214);
            addView(c.this.f17566c);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        }

        @Override // android.view.View
        public void onMeasure(int i2, int i3) {
            super.onMeasure(i2, i3);
            setMeasuredDimension(216, 214);
        }
    }

    public class e extends View implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Paint f17594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f17595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Drawable f17596c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Rect f17597d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f17598e;

        public e(Context context) {
            super(context);
            this.f17594a = new Paint();
            this.f17597d = new Rect();
            init();
        }

        public final void init() {
            this.f17594a.setAntiAlias(true);
            this.f17594a.setFilterBitmap(true);
            this.f17594a.setTextSize(40.0f);
            this.f17594a.setTextAlign(Paint.Align.CENTER);
            this.f17594a.setColor(-1);
            BitmapDrawable bitmapDrawableA = r0.a("ui/guesture/bar_p.png");
            this.f17596c = bitmapDrawableA;
            bitmapDrawableA.setBounds(0, 0, 174, 4);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float f2 = y0.f.f18032c;
            float f3 = y0.f.f18044g;
            if (c.this.f17571h != 0) {
                if (c.this.f17571h == 1) {
                    if (c.this.f17577n == null) {
                        Log.d("LG", "onDraw mDown");
                        c.this.f17577n = r0.a("ui/guesture/down.png");
                        c.this.f17577n.setBounds(0, 0, 216, 214);
                        c.this.f17567d.setBackground(c.this.f17577n);
                        c.this.f17574k = null;
                    }
                } else if (c.this.f17571h == 2) {
                    if (c.this.f17574k == null) {
                        Log.d("LG", "onDraw  mNext");
                        c.this.f17574k = r0.a("ui/guesture/next.png");
                        c.this.f17574k.setBounds(0, 0, 216, 214);
                        c.this.f17567d.setBackground(c.this.f17574k);
                        c.this.f17577n = null;
                    }
                } else if (c.this.f17571h == 3) {
                    if (c.this.f17575l == null) {
                        Log.d("LG", "onDraw  mUp");
                        c.this.f17575l = r0.a("ui/guesture/up.png");
                        c.this.f17575l.setBounds(0, 0, 216, 214);
                        c.this.f17567d.setBackground(c.this.f17575l);
                        c.this.f17576m = null;
                    }
                } else if (c.this.f17571h == 4 && c.this.f17576m == null) {
                    Log.d("LG", "onDraw  mPrev");
                    c.this.f17576m = r0.a("ui/guesture/prev.png");
                    c.this.f17576m.setBounds(0, 0, 216, 214);
                    c.this.f17567d.setBackground(c.this.f17576m);
                    c.this.f17575l = null;
                }
                this.f17598e = 0L;
                return;
            }
            if (y0.f.f18050i != 0 || f2 == 0.0f) {
                if (c.this.f17573j == null) {
                    Log.d("LG", "setBackground");
                    c.this.f17573j = r0.a("ui/guesture/mute.png");
                    c.this.f17567d.setBackground(c.this.f17573j);
                    c.this.f17572i = null;
                }
                f2 = 0.0f;
            } else if (c.this.f17572i == null) {
                Log.d("LG", "onDraw DataSound");
                c.this.f17572i = r0.a("ui/guesture/volume.png");
                c.this.f17567d.setBackground(c.this.f17572i);
                c.this.f17573j = null;
            }
            if (f2 == 0.0f) {
                this.f17594a.setColor(-65536);
            } else {
                this.f17594a.setColor(-1);
            }
            canvas.drawText(ProxyProperties.LOCAL_EXCL_LIST + ((int) f2), 181.0f, (getHeight() >> 1) + 13, this.f17594a);
            canvas.save();
            canvas.translate(20.0f, 186.0f);
            this.f17597d.set(0, 0, (int) ((this.f17595b * 174.0f) / f3), 4);
            canvas.clipRect(this.f17597d);
            this.f17596c.draw(canvas);
            canvas.restore();
            if (this.f17595b == f2) {
                this.f17598e = 0L;
                return;
            }
            long drawingTime = getDrawingTime();
            if (this.f17598e == 0) {
                this.f17598e = drawingTime - 33;
            }
            float f4 = ((drawingTime - this.f17598e) * f3) / 200.0f;
            this.f17598e = drawingTime;
            if (Math.abs(this.f17595b - f2) < f4) {
                this.f17595b = f2;
            } else {
                float f5 = this.f17595b;
                if (f5 > f2) {
                    this.f17595b = f5 - f4;
                } else {
                    this.f17595b = f5 + f4;
                }
            }
            invalidate();
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public final void A() {
        this.f17569f = this.f17570g;
        if (this.f17568e) {
            return;
        }
        this.f17568e = true;
        j0.f16910j.c(this);
    }

    @Override // ui.b
    public void b(int i2) {
        Log.d("LG", "mShowMode = " + i2);
        this.f17571h = i2;
    }

    @Override // ui.b
    public void c() {
        if (!isShowing() || this.f17566c == null) {
            return;
        }
        m.a().post(this.f17579p);
    }

    @Override // ui.b.a
    public void d() {
        if (isShowing()) {
            m.a().post(this.f17580q);
        }
    }

    @Override // ui.b.a
    public void e() {
        m.a().post(this.f17578o);
    }

    @Override // ui.b
    public boolean isShowing() {
        PopupWindow popupWindow = this.f17565b;
        return popupWindow != null && popupWindow.isShowing();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f17569f--;
        Log.d("LG", "mTickRemain = " + this.f17569f);
        if (this.f17569f <= 0) {
            hide();
            j0.f16910j.d(this);
            this.f17568e = false;
        }
    }
}
