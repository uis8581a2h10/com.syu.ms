package n1;

import a.f;
import a.i;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.ProxyProperties;
import android.view.View;
import android.view.WindowManager;
import java.util.ArrayList;
import o1.m;

/* JADX INFO: loaded from: classes2.dex */
public class c extends View {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f16655g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o1.c<String> f16656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<b> f16657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Paint f16659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16661f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.invalidate();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f16663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f16664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Paint.Align f16665c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f16666d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f16667e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f16668f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f16669g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f16670h;

        public /* synthetic */ b(c cVar, int i2, String str, String str2, Paint.Align align, int i3, int i4, int i5, int i6, a aVar) {
            this(i2, str, str2, align, i3, i4, i5, i6);
        }

        public final boolean h(String str) {
            return str.equals(this.f16663a);
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.f16664b;
            if (str == null || str.isEmpty()) {
                return;
            }
            for (b bVar : c.this.f16657b) {
                if (bVar.h(this.f16663a)) {
                    c.this.f16657b.remove(bVar);
                    break;
                }
            }
            int i2 = this.f16666d;
            if (i2 < 0) {
                this.f16666d = 0;
            } else if (i2 > c.this.f16657b.size()) {
                this.f16666d = c.this.f16657b.size();
            }
            int i3 = this.f16667e;
            int i4 = this.f16669g;
            if (i3 > i4) {
                this.f16667e = i4;
            }
            c.this.f16657b.add(this.f16666d, this);
            c.this.k();
        }

        public b(int i2, String str, String str2, Paint.Align align, int i3, int i4, int i5, int i6) {
            this.f16666d = i2;
            this.f16663a = str;
            this.f16664b = str2;
            this.f16665c = align;
            this.f16667e = i3;
            this.f16668f = i4;
            this.f16669g = i5;
            this.f16670h = i6;
        }
    }

    /* JADX INFO: renamed from: n1.c$c, reason: collision with other inner class name */
    public class RunnableC0084c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f16672a;

        public /* synthetic */ RunnableC0084c(c cVar, String str, a aVar) {
            this(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            for (b bVar : c.this.f16657b) {
                if (bVar.h(this.f16672a)) {
                    c.this.f16657b.remove(bVar);
                    if (c.this.f16658c) {
                        c.this.invalidate();
                        return;
                    }
                    return;
                }
            }
        }

        public RunnableC0084c(String str) {
            this.f16672a = str;
        }
    }

    public c(Context context) {
        super(context);
        this.f16656a = new o1.c<>(0);
        this.f16657b = new ArrayList<>(10);
        this.f16658c = false;
        Paint paint = new Paint();
        this.f16659d = paint;
        this.f16660e = true;
        this.f16661f = ProxyProperties.LOCAL_EXCL_LIST;
        paint.setAntiAlias(true);
    }

    public final void k() {
        if (this.f16658c) {
            invalidate();
            return;
        }
        WindowManager.LayoutParams layoutParamsE = i.e(-1, -1);
        layoutParamsE.gravity = 17;
        f.y().addView(this, layoutParamsE);
        this.f16658c = true;
    }

    public void l(int i2, String str, String str2, Paint.Align align, int i3, int i4, int i5, int i6) {
        if (f16655g) {
            return;
        }
        synchronized (this.f16656a) {
            this.f16656a.f(str, 1);
            m.a().post(new b(this, i2, str, str2, align, i3, i4, i5, i6, null));
        }
    }

    public void m(String str) {
        synchronized (this.f16656a) {
            if (this.f16656a.d(str, 0) != 0) {
                this.f16656a.g(str);
                m.a().post(new RunnableC0084c(this, str, null));
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width = getWidth();
        int i2 = 0;
        for (b bVar : this.f16657b) {
            canvas.save();
            int i3 = bVar.f16669g + i2;
            canvas.clipRect(0, i2, width, i3);
            this.f16659d.setColor(bVar.f16670h);
            canvas.drawColor(bVar.f16670h);
            if (bVar.f16667e > 0 && ((bVar.f16668f >> 24) & 255) != 0) {
                Paint.Align align = bVar.f16665c;
                this.f16659d.setTextAlign(align);
                this.f16659d.setTextSize(bVar.f16667e);
                this.f16659d.setColor(bVar.f16668f);
                int i4 = i2 + (bVar.f16669g >> 1) + (bVar.f16667e >> 2);
                if (align == Paint.Align.LEFT) {
                    canvas.drawText(bVar.f16664b, 10.0f, i4, this.f16659d);
                } else if (align == Paint.Align.CENTER) {
                    canvas.drawText(bVar.f16664b, width >> 1, i4, this.f16659d);
                } else {
                    canvas.drawText(bVar.f16664b, width - 10, i4, this.f16659d);
                }
            }
            canvas.restore();
            i2 = i3;
        }
    }

    public void setText(String str) {
        this.f16661f = str;
        m.a().post(new a());
    }
}
