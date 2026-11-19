package module.canbus;

import android.net.UrlQuerySanitizer;
import k0.nt;
import k0.ot;
import k0.pt;
import k0.st;
import o1.o0;

/* JADX INFO: loaded from: classes2.dex */
public class v extends nt {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f14902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f14903j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f14904k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f14905l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f14906m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f14907n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f14908o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f14909p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f14910q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f14911r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f14912s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f14913t = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 35, 37, 40};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f14914u = {250, 251, i.a.Theme_dialogTitleDecorLayout, 254, 255, 0, 1, 2, 3, 5, 6};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f14915v = {250, 250, 251, 251, 252, i.a.Theme_dialogTitleDecorLayout, 254, 255, 0, 1, 2, 3, 4, 5, 5, 6, 6};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final o1.f<c> f14916w = new o1.f<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14918c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f14919d = {new int[]{1, 2}, new int[]{2, 67}, new int[]{3, 68}, new int[]{4, 7}, new int[]{5, 8}, new int[]{6, 12}, new int[]{7, 18}, new int[]{8, 26}, new int[]{9, 5}, new int[]{10, 64}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f14920e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14921f = 100;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f14922g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14923h = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.j();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.a()) {
                if (v.this.f14921f > 100) {
                    v.e3(v.this);
                    if (v.this.f14923h == v.this.f14921f / 100) {
                        v.this.f14923h = 0;
                        return;
                    }
                }
                int i2 = u0.b.f17301a0;
                int i3 = u0.b.f17315f;
                int i4 = y0.f.f18050i;
                if (i2 == 0 || i3 == 0 || i4 == 1) {
                    int unused = v.f14903j = v.f14913t[0];
                } else {
                    int unused2 = v.f14903j = v.f14913t[o0.a(y0.f.f18032c, 0, 36)];
                }
                if (v.this.f8513a.f8825b == 1 && v.f14902i != v.f14903j) {
                    v.this.B3();
                }
                if (v.this.f8513a.f8827d == 1) {
                    if (v.f14904k != v.f14906m) {
                        v.this.y3();
                    }
                    if (v.f14905l != v.f14908o) {
                        v.this.A3();
                    }
                }
                if (v.this.f8513a.f8826c == 1) {
                    if (v.f14909p != v.f14911r) {
                        v.this.z3();
                    }
                    if (v.f14910q != v.f14912s) {
                        v.this.x3();
                    }
                }
            }
        }
    }

    public static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14927b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14928c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f14929d;

        public c(int i2, int i3) {
            this.f14926a = i2;
            this.f14929d = i3;
        }

        public synchronized void a(int i2) {
            this.f14927b = i2;
            if (!this.f14928c) {
                this.f14928c = true;
                o1.k.a().postDelayed(this, this.f14929d);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            z.k.s(227, 133, 2, this.f14926a, this.f14927b);
            this.f14928c = false;
        }
    }

    public static /* synthetic */ int e3(v vVar) {
        int i2 = vVar.f14923h;
        vVar.f14923h = i2 + 1;
        return i2;
    }

    public static void v3(int i2, int i3) {
        c cVarC = f14916w.c(i2);
        if (cVarC != null) {
            cVarC.a(i3);
        }
    }

    public final synchronized void A3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        v3(3, f14908o);
    }

    public final synchronized void B3() {
        if (this.f8513a.f8825b == 0) {
            return;
        }
        int i2 = f14902i;
        int i3 = f14903j;
        if (i2 < i3) {
            i2++;
        } else if (i2 > i3) {
            i2--;
        }
        v3(1, i2);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void P2(int[] iArr) {
        if (pt.a() && this.f8513a.f8827d == 1) {
            int[] iArr2 = f14914u;
            int[] iArr3 = y0.f.f18033c0;
            f14906m = iArr2[o0.a(iArr3[0] >> 1, 0, 10)];
            f14907n = iArr2[o0.a(iArr3[1] >> 1, 0, 10)];
            f14908o = iArr2[o0.a(iArr3[2] >> 1, 0, 10)];
        }
    }

    @Override // k0.nt
    public void R2(int[] iArr) {
        if (pt.a() && this.f8513a.f8826c == 1) {
            int[] iArr2 = f14915v;
            f14911r = iArr2[o0.a(y0.f.f18056l, 0, 16)];
            f14912s = iArr2[o0.a(y0.f.f18052j, 0, 16)];
        }
    }

    @Override // k0.nt
    public void S2() {
        if (pt.a()) {
            l0.e0.e(1);
            w0.e.f17810a.a(this.f14920e, 1);
            u0.c.f17369a.a(this.f14920e, 1);
            u0.c.f17387s.a(this.f14920e, 1);
            u0.c.f17388t.a(this.f14920e, 1);
            l0.b0.b(this.f14920e);
        }
        int i2 = (pt.f9191a >> 16) & 65535;
        ot otVar = this.f8513a;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        if (i2 != 2) {
            otVar.f8828e = 0;
            otVar.f8829f = 0;
            otVar.f8825b = 0;
            otVar.f8826c = 0;
            otVar.f8827d = 0;
            return;
        }
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8832i = 0;
        otVar.f8825b = 1;
        otVar.f8826c = 1;
        otVar.f8827d = 1;
        if (pt.a()) {
            init();
            l0.b0.a(this.f14922g);
            w3();
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 1) {
            if (b2 == 2) {
                int i4 = ((bArr[i2 + 5] << 0) & 255) | ((bArr[i2 + 4] << 8) & 65280);
                u0.d.A3(((32768 & i4) != 0 ? 1000 - i4 : i4 + 1000) & UrlQuerySanitizer.IllegalCharacterValueSanitizer.ALL_OK);
                return;
            }
            if (b2 == 5) {
                int i5 = i2 + 2;
                if ((bArr[i5] & 128) != 0) {
                    st.m(bArr[i5], 0, 128, true, 40);
                    return;
                } else {
                    st.j(bArr[i5], 0, 0, 40);
                    return;
                }
            }
            if (b2 == 64 && pt.a()) {
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                byte b5 = bArr[i2 + 4];
                byte b6 = bArr[i2 + 5];
                f14909p = o0.a(bArr[i2 + 6] & 255, 0, 14);
                f14910q = o0.a(b6 & 255, 0, 14);
                f14904k = o0.a(b4 & 255, 2, 12);
                f14905l = o0.a(b5 & 255, 2, 12);
                f14902i = o0.a(b3 & 255, 0, 63);
                return;
            }
            return;
        }
        if (pt.a()) {
            byte b7 = bArr[i2 + 2];
            byte b8 = bArr[i2 + 3];
            this.f14918c = b7 & 255;
            int i6 = 0;
            while (true) {
                iArr = this.f14919d;
                if (i6 >= iArr.length) {
                    break;
                }
                int i7 = this.f14918c;
                if (i7 == iArr[i6][0]) {
                    if (i7 == 0) {
                        break;
                    }
                    this.f14917b = i6;
                    break;
                }
                i6++;
            }
            if ((b8 & 255) != 0) {
                if (i6 < iArr.length) {
                    l0.b0.l0(iArr[i6][1], 0);
                }
            } else if (i6 <= iArr.length) {
                l0.b0.l0(iArr[this.f14917b][1], 1);
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        l0.e0.e(0);
        w0.e.f17810a.d(this.f14920e);
        w0.e.f17814e.d(this.f14920e);
        u0.c.f17369a.d(this.f14920e);
        u0.c.f17387s.d(this.f14920e);
        u0.c.f17388t.d(this.f14920e);
        l0.b0.p0(this.f14920e);
        l0.b0.o0(this.f14922g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }

    @Override // k0.nt
    public void Z2(int i2) {
        if (pt.a() && this.f8513a.f8825b == 1) {
            f14903j = f14913t[o0.a(i2, 0, 36)];
        }
    }

    public final void init() {
        o1.f<c> fVar = f14916w;
        fVar.f(5, new c(5, 100));
        fVar.f(4, new c(4, 100));
        fVar.f(2, new c(2, 100));
        fVar.f(3, new c(3, 100));
        fVar.f(1, new c(1, 100));
    }

    public final void w3() {
        Z2(y0.f.f18032c);
        P2(null);
        R2(null);
    }

    public final synchronized void x3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        v3(4, f14912s);
    }

    public final synchronized void y3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        v3(2, f14906m);
    }

    public final synchronized void z3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        v3(5, f14911r);
    }
}
