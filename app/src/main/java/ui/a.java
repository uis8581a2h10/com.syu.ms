package ui;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.ProxyProperties;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import app.App;
import com.syu.ms.R;
import o1.j0;
import o1.m;
import o1.q0;
import o1.r0;
import o1.s0;

/* JADX INFO: loaded from: classes2.dex */
public class a extends ui.b.a implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PopupWindow f17508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f17509d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f17513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f17514i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17507b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17510e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17511f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17512g = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g f17515j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f17516k = new RunnableC0115a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f17517l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f17518m = new c();

    /* JADX INFO: renamed from: ui.a$a, reason: collision with other inner class name */
    public class RunnableC0115a implements Runnable {

        /* JADX INFO: renamed from: ui.a$a$a, reason: collision with other inner class name */
        public class C0116a implements PopupWindow.OnDismissListener {
            public C0116a() {
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                n1.a.f16639a.a();
                a.this.f17511f = 0;
                a.e.f(a.this.f17508c);
                y0.h.R(0);
                Log.e("VOL", "====================>>> hidded vol window");
            }
        }

        public RunnableC0115a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int iM;
            if (a.this.f17508c == null) {
                Log.e("VOL", "Control Bar =====>>> create window");
                PopupWindow popupWindow = a.this.f17508c = new PopupWindow(App.c());
                popupWindow.setWidth(-2);
                popupWindow.setHeight(-2);
                popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                popupWindow.setOutsideTouchable(true);
                popupWindow.setOnDismissListener(new C0116a());
                a aVar = a.this;
                d dVar = aVar.f17513h;
                if (dVar.f17526d == 0) {
                    int i2 = dVar.f17525c;
                    if (i2 == 48 || i2 == 80 || i2 == 17) {
                        a aVar2 = a.this;
                        App appC = App.c();
                        d dVar2 = a.this.f17513h;
                        aVar.f17509d = aVar2.new i(appC, 0, dVar2.f17523a, dVar2.f17528f);
                    } else if (i2 == 8388611 || i2 == 8388613) {
                        a aVar3 = a.this;
                        App appC2 = App.c();
                        d dVar3 = a.this.f17513h;
                        aVar.f17509d = aVar3.new i(appC2, 1, dVar3.f17523a, dVar3.f17528f);
                    }
                } else {
                    int i3 = dVar.f17525c;
                    if (i3 == 48 || i3 == 80 || i3 == 17) {
                        aVar.f17509d = a.this.new h(App.c(), 0, a.this.f17513h.f17523a);
                    } else if (i3 == 8388611 || i3 == 8388613) {
                        aVar.f17509d = a.this.new h(App.c(), 1, a.this.f17513h.f17523a);
                    }
                }
                if (!s0.t(a.this.f17513h.f17536n)) {
                    a.this.f17509d.setBackground(r0.a(a.this.f17513h.f17523a + a.this.f17513h.f17536n));
                }
                popupWindow.setContentView(a.this.f17509d);
                a.this.f17508c.setAnimationStyle(R.style.AnimScale);
            }
            Log.e("VOL", "====================>>> to show vol window");
            a.e.b(a.this.f17508c);
            if (a.f.s().getWindowToken() == null) {
                Log.e("VOL", "====================>>> RootView not attached!!");
                m.a().postDelayed(this, 100L);
                return;
            }
            int i4 = a.this.f17513h.f17525c;
            int i5 = 30;
            if (i4 == 48) {
                iM = s0.m("sys.lsec.status_bar_height", 60) + 20;
                i5 = 0;
            } else if (i4 == 8388611 || i4 == 8388613) {
                iM = 0;
            } else {
                iM = 0;
                i5 = 0;
            }
            a.this.f17509d.setPadding(0, 0, 0, 0);
            if (!q0.v()) {
                y0.h.R(1);
                a.this.f17508c.showAtLocation(a.f.s(), a.this.f17513h.f17525c, i5, iM);
                if (a.this.f17514i != null) {
                    a.this.f17514i.a(true);
                }
            } else if (u0.b.k2) {
                y0.h.R(1);
                a.this.f17508c.showAtLocation(a.f.s(), a.this.f17513h.f17525c, i5, iM);
                if (a.this.f17514i != null) {
                    a.this.f17514i.a(true);
                }
            }
            a.this.o();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f17509d.invalidate();
            a.this.o();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f17508c.dismiss();
            if (a.this.f17514i != null) {
                a.this.f17514i.a(false);
            }
        }
    }

    public static class d {
        public Bar.a A;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f17523a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f17525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f17526d;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f17536n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f17537o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public String f17538p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public String f17539q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public String f17540r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public String f17541s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public String f17542t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public String f17543u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public String f17544v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public String f17545w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public String f17546x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public String f17547y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public View.OnClickListener f17548z;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f17524b = ProxyProperties.LOCAL_EXCL_LIST;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f17527e = 100;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f17528f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f17529g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f17530h = -2;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f17531i = -2;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f17532j = 32;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int[] f17533k = {-1, -65536};

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Rect f17534l = new Rect(-1, -1, -1, -1);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Rect f17535m = new Rect(-1, -1, -1, -1);

        public a a() {
            return new a(this);
        }

        public d b(String str) {
            this.f17536n = str;
            return this;
        }

        public d c(String str) {
            this.f17545w = str;
            return this;
        }

        public d d(String str) {
            this.f17546x = str;
            return this;
        }

        public d e(String str) {
            this.f17543u = str;
            return this;
        }

        public d f(String str) {
            this.f17541s = str;
            return this;
        }

        public d g(String str) {
            this.f17539q = str;
            return this;
        }

        public d h(int i2) {
            this.f17525c = i2;
            return this;
        }

        public d i(boolean z2) {
            this.f17528f = z2;
            return this;
        }

        public d j(Rect rect) {
            this.f17535m = rect;
            return this;
        }

        public d k(String str) {
            this.f17547y = str;
            return this;
        }

        public d l(String str) {
            this.f17537o = str;
            return this;
        }

        public d m(View.OnClickListener onClickListener) {
            this.f17548z = onClickListener;
            return this;
        }

        public d n(Bar.a aVar) {
            this.A = aVar;
            return this;
        }

        public d o(int i2) {
            this.f17527e = i2;
            return this;
        }

        public d p(String str) {
            Log.e("VOL", " setResDir : " + str);
            this.f17523a = str;
            return this;
        }

        public d q(int[] iArr) {
            this.f17533k = iArr;
            return this;
        }

        public d r(String str) {
            this.f17524b = str;
            return this;
        }

        public d s(Rect rect) {
            this.f17534l = rect;
            return this;
        }

        public d t(int i2) {
            this.f17532j = i2;
            return this;
        }

        public d u(int i2) {
            this.f17526d = i2;
            return this;
        }
    }

    public interface e {
        void f(int i2, boolean z2);
    }

    public interface f {
        void a(boolean z2);
    }

    public interface g {
        int a();

        String b(int i2, int i3);
    }

    public class h extends FrameLayout implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f17549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Bar f17550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImageView f17551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f17552d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Drawable f17553e;

        public h(Context context, int i2, String str) {
            super(context);
            j(i2, str);
        }

        @Override // ui.a.e
        public void f(int i2, boolean z2) {
            if (z2) {
                i2 = 0;
            }
            ImageView imageView = this.f17551c;
            if (imageView != null) {
                imageView.setImageDrawable(i2 == 0 ? this.f17552d : this.f17553e);
            }
            TextView textView = this.f17549a;
            if (textView != null) {
                textView.setText(ProxyProperties.LOCAL_EXCL_LIST + i2);
                d dVar = a.this.f17513h;
                int[] iArr = dVar.f17533k;
                if (iArr == null || iArr.length <= 0) {
                    this.f17549a.setTextColor((dVar.f17529g || i2 != 0) ? -1 : -65536);
                } else {
                    int i3 = iArr[0];
                    int i4 = iArr[iArr.length - 1];
                    TextView textView2 = this.f17549a;
                    if (!dVar.f17529g && i2 == 0) {
                        i3 = i4;
                    }
                    textView2.setTextColor(i3);
                }
            }
            Bar bar = this.f17550b;
            if (bar != null) {
                bar.setTarget(i2);
            }
        }

        public FrameLayout.LayoutParams h(int i2, int i3, int i4) {
            return i(i2, i3, i4, -1, -1, -1, -1);
        }

        public FrameLayout.LayoutParams i(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i3, i4);
            if (i5 >= 0) {
                layoutParams.leftMargin = i5;
            }
            if (i6 >= 0) {
                layoutParams.topMargin = i6;
            }
            if (i7 >= 0) {
                layoutParams.rightMargin = i7;
            }
            if (i8 >= 0) {
                layoutParams.bottomMargin = i8;
            }
            return layoutParams;
        }

        public void j(int i2, String str) {
            if (!s0.t(a.this.f17513h.f17537o)) {
                this.f17552d = r0.b(a.this.f17513h.f17523a + a.this.f17513h.f17537o, a.this.f17513h.f17523a + a.this.f17513h.f17538p);
            }
            if (!s0.t(a.this.f17513h.f17539q)) {
                this.f17553e = r0.b(a.this.f17513h.f17523a + a.this.f17513h.f17539q, a.this.f17513h.f17523a + a.this.f17513h.f17540r);
            }
            boolean z2 = i2 == 0;
            TextView textView = new TextView(getContext());
            this.f17549a = textView;
            textView.setTextSize(0, a.this.f17513h.f17532j);
            this.f17549a.setGravity(17);
            this.f17550b = new Bar(getContext(), str, a.this.f17513h.f17527e, i2);
            if (!s0.t(a.this.f17513h.f17545w)) {
                this.f17550b.setNormalDrawable(r0.a(str + a.this.f17513h.f17545w));
            }
            if (!s0.t(a.this.f17513h.f17546x)) {
                this.f17550b.setProgressDrawable(r0.a(str + a.this.f17513h.f17546x));
            }
            if (!s0.t(a.this.f17513h.f17547y)) {
                this.f17550b.setNodeDrawable(r0.a(str + a.this.f17513h.f17547y));
            }
            this.f17551c = new ImageView(getContext());
            if (z2) {
                addView(this.f17550b, h(-2, -2, 17));
                ImageView imageView = this.f17551c;
                Rect rect = a.this.f17513h.f17535m;
                addView(imageView, i(-2, -2, 8388627, rect.left, rect.top, rect.right, rect.bottom));
                d dVar = a.this.f17513h;
                int i3 = dVar.f17530h;
                int i4 = i3 < 0 ? -2 : i3;
                int i5 = dVar.f17531i;
                int i6 = i5 < 0 ? -2 : i5;
                TextView textView2 = this.f17549a;
                Rect rect2 = dVar.f17534l;
                addView(textView2, i(i4, i6, 8388627, rect2.left, rect2.top, rect2.right, rect2.bottom));
            } else {
                addView(this.f17550b, new FrameLayout.LayoutParams(-2, -2, 17));
                ImageView imageView2 = this.f17551c;
                Rect rect3 = a.this.f17513h.f17535m;
                addView(imageView2, i(-2, -2, 49, rect3.left, rect3.top, rect3.right, rect3.bottom));
                d dVar2 = a.this.f17513h;
                int i7 = dVar2.f17530h;
                int i8 = i7 < 0 ? -2 : i7;
                int i9 = dVar2.f17531i;
                int i10 = i9 < 0 ? -2 : i9;
                TextView textView3 = this.f17549a;
                Rect rect4 = dVar2.f17534l;
                addView(textView3, i(i8, i10, 48, rect4.left, rect4.top, rect4.right, rect4.bottom));
            }
            this.f17551c.setOnClickListener(a.this.f17513h.f17548z);
            this.f17550b.setOnProgressListener(a.this.f17513h.A);
        }
    }

    public class i extends LinearLayout implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f17555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Bar f17556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImageView f17557c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f17558d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Drawable f17559e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Drawable f17560f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Drawable f17561g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f17562h;

        public i(Context context, int i2, String str, boolean z2) {
            super(context);
            this.f17562h = true;
            this.f17562h = z2;
            h(i2, str);
        }

        @Override // ui.a.e
        public void f(int i2, boolean z2) {
            Drawable drawable;
            Drawable drawable2;
            Drawable drawable3;
            if (z2) {
                i2 = 0;
            }
            boolean z3 = u0.b.D != 2;
            ImageView imageView = this.f17557c;
            if (imageView != null) {
                if (z3 || (drawable2 = this.f17560f) == null) {
                    if (i2 != 0 || (drawable = this.f17559e) == null) {
                        drawable = this.f17558d;
                    }
                    imageView.setImageDrawable(drawable);
                } else {
                    if (i2 == 0 && (drawable3 = this.f17561g) != null) {
                        drawable2 = drawable3;
                    }
                    imageView.setImageDrawable(drawable2);
                }
            }
            TextView textView = this.f17555a;
            if (textView != null) {
                textView.setText(ProxyProperties.LOCAL_EXCL_LIST + i2);
                this.f17555a.setTextColor((a.this.f17513h.f17529g || i2 != 0) ? -1 : -65536);
            }
            Bar bar = this.f17556b;
            if (bar != null) {
                bar.setTarget(i2);
            }
        }

        public void h(int i2, String str) {
            setOrientation(i2);
            if (!s0.t(a.this.f17513h.f17537o)) {
                String str2 = a.this.f17513h.f17523a + a.this.f17513h.f17537o;
                StringBuilder sb = new StringBuilder();
                sb.append(a.this.f17513h.f17523a);
                d dVar = a.this.f17513h;
                String str3 = dVar.f17538p;
                if (str3 == null) {
                    str3 = dVar.f17537o;
                }
                sb.append(str3);
                this.f17558d = r0.b(str2, sb.toString());
            }
            if (!s0.t(a.this.f17513h.f17541s)) {
                String str4 = a.this.f17513h.f17523a + a.this.f17513h.f17541s;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(a.this.f17513h.f17523a);
                d dVar2 = a.this.f17513h;
                String str5 = dVar2.f17542t;
                if (str5 == null) {
                    str5 = dVar2.f17541s;
                }
                sb2.append(str5);
                this.f17560f = r0.b(str4, sb2.toString());
            }
            if (!s0.t(a.this.f17513h.f17539q)) {
                String str6 = a.this.f17513h.f17523a + a.this.f17513h.f17539q;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(a.this.f17513h.f17523a);
                d dVar3 = a.this.f17513h;
                String str7 = dVar3.f17540r;
                if (str7 == null) {
                    str7 = dVar3.f17539q;
                }
                sb3.append(str7);
                this.f17559e = r0.b(str6, sb3.toString());
            }
            if (!s0.t(a.this.f17513h.f17543u)) {
                String str8 = a.this.f17513h.f17523a + a.this.f17513h.f17543u;
                StringBuilder sb4 = new StringBuilder();
                sb4.append(a.this.f17513h.f17523a);
                d dVar4 = a.this.f17513h;
                String str9 = dVar4.f17544v;
                if (str9 == null) {
                    str9 = dVar4.f17543u;
                }
                sb4.append(str9);
                this.f17561g = r0.b(str8, sb4.toString());
            }
            boolean z2 = i2 == 0;
            setGravity(z2 ? 16 : 1);
            TextView textView = new TextView(getContext());
            this.f17555a = textView;
            textView.setTextSize(0, a.this.f17513h.f17532j);
            this.f17555a.setGravity(17);
            this.f17556b = new Bar(getContext(), str, a.this.f17513h.f17527e, i2);
            if (!s0.t(a.this.f17513h.f17545w)) {
                this.f17556b.setNormalDrawable(r0.a(str + a.this.f17513h.f17545w));
            }
            if (!s0.t(a.this.f17513h.f17546x)) {
                this.f17556b.setProgressDrawable(r0.a(str + a.this.f17513h.f17546x));
            }
            if (!s0.t(a.this.f17513h.f17547y)) {
                this.f17556b.setNodeDrawable(r0.a(str + a.this.f17513h.f17547y));
            }
            ImageView imageView = new ImageView(getContext());
            this.f17557c = imageView;
            if (z2) {
                addView(imageView, new LinearLayout.LayoutParams(-2, -2));
                addView(this.f17556b, new LinearLayout.LayoutParams(-2, -2));
                if (!s0.t(a.this.f17513h.f17524b)) {
                    TextView textView2 = new TextView(getContext());
                    textView2.setGravity(17);
                    textView2.setTextColor(-1);
                    textView2.setText(a.this.f17513h.f17524b);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    addView(textView2, layoutParams);
                }
                if (this.f17562h) {
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    addView(this.f17555a, layoutParams2);
                }
            } else {
                if (this.f17562h) {
                    addView(this.f17555a, new LinearLayout.LayoutParams(-2, -2));
                }
                addView(this.f17556b, new LinearLayout.LayoutParams(-2, -2));
                addView(this.f17557c, new LinearLayout.LayoutParams(-2, -2));
            }
            this.f17557c.setOnClickListener(a.this.f17513h.f17548z);
            this.f17556b.setOnProgressListener(a.this.f17513h.A);
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i2, int i3) {
            super.onMeasure(i2, i3);
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                getChildAt(i4);
            }
        }
    }

    public a(d dVar) {
        this.f17513h = dVar;
    }

    @Override // ui.b
    public void b(int i2) {
    }

    @Override // ui.b
    public void c() {
        if (!isShowing() || this.f17509d == null) {
            return;
        }
        m.a().post(this.f17517l);
    }

    @Override // ui.b.a
    public void d() {
        if (isShowing()) {
            m.a().post(this.f17518m);
        }
    }

    @Override // ui.b.a
    public void e() {
        Log.e("VOL", "====>>> Control Bar show");
        m.a().removeCallbacks(this.f17516k);
        m.a().post(this.f17516k);
    }

    @Override // ui.b
    public boolean isShowing() {
        PopupWindow popupWindow = this.f17508c;
        return popupWindow != null && popupWindow.isShowing();
    }

    public void m() {
        this.f17508c = null;
    }

    public void n(int i2, int i3) {
        m();
        g gVar = this.f17515j;
        if (gVar != null) {
            this.f17513h.p(gVar.b(i2, i3));
            this.f17513h.t(this.f17515j.a());
        }
    }

    public void o() {
        this.f17511f = this.f17512g + 1;
        if (this.f17510e) {
            return;
        }
        this.f17510e = true;
        j0.f16910j.c(this);
    }

    public void p(g gVar) {
        this.f17515j = gVar;
    }

    public void q(f fVar) {
        this.f17514i = fVar;
    }

    public void r(int i2) {
        this.f17512g = i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i2 = this.f17511f - 1;
        this.f17511f = i2;
        if (i2 <= 0) {
            hide();
            j0.f16910j.d(this);
            this.f17510e = false;
        }
    }

    public void s(int i2, boolean z2) {
        KeyEvent.Callback callback = this.f17509d;
        if (callback == null || !(callback instanceof e)) {
            return;
        }
        ((e) callback).f(i2, z2);
    }
}
