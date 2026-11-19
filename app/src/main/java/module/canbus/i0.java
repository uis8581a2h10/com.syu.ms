package module.canbus;

import android.os.SystemProperties;
import k0.nt;
import k0.ot;
import k0.pt;
import k0.st;
import o1.o0;

/* JADX INFO: loaded from: classes2.dex */
public class i0 extends nt {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f14312n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f14313o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f14314p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f14315q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f14316r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f14317s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f14318t = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 34, 36, 37, 38};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f14319u = {1, 2, 3, 4, 5, 6, 8, 9, 10, 11, 12, 13, 14, 15, 17, 18, 19};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final o1.f<g> f14320v = new o1.f<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14322c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f14323d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f14324e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f14325f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f14326g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f14327h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f14328i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14329j = 100;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f14330k = new e();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14331l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f14332m = new f();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.L();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, 132, 2, 1, u0.b.f17301a0);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(i0.this.f14328i);
            i0.this.f14326g = (byte) 5;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i0 i0Var = i0.this;
            byte b2 = (byte) (i0Var.f14326g - 1);
            i0Var.f14326g = b2;
            if (b2 <= 0) {
                l0.b0.p0(i0Var.f14328i);
                i0.this.f14326g = (byte) 5;
                return;
            }
            if (pt.f9195c == 49) {
                z.k.s(227, 132, 5, 10);
                z.k.s(227, 132, 6, 10);
                z.k.s(227, 132, 7, 10);
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.a()) {
                if (i0.this.f14329j > 100) {
                    i0.h3(i0.this);
                    if (i0.this.f14331l == i0.this.f14329j / 100) {
                        i0.this.f14331l = 0;
                        return;
                    }
                }
                int i2 = u0.b.f17301a0;
                int i3 = u0.b.f17315f;
                int i4 = y0.f.f18050i;
                if (i2 == 0 || i3 == 0 || i4 == 1) {
                    int unused = i0.f14313o = i0.f14318t[0];
                } else {
                    int unused2 = i0.f14313o = i0.f14318t[o0.a(y0.f.f18032c, 0, 36)];
                }
                if (i0.this.f8513a.f8825b == 1 && i0.f14312n != i0.f14313o) {
                    i0.this.u3();
                }
                if (i0.this.f8513a.f8826c == 1) {
                    if (i0.f14314p != i0.f14316r) {
                        i0.this.t3();
                    }
                    if (i0.f14315q != i0.f14317s) {
                        i0.this.s3();
                    }
                }
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i0.this.u3();
        }
    }

    public static class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14341c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f14342d;

        public g(int i2, int i3) {
            this.f14339a = i2;
            this.f14342d = i3;
        }

        public synchronized void a(int i2) {
            this.f14340b = i2;
            if (!this.f14341c) {
                this.f14341c = true;
                o1.k.a().postDelayed(this, this.f14342d);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            z.k.s(227, 132, 2, this.f14339a, this.f14340b);
            this.f14341c = false;
        }
    }

    public static /* synthetic */ int h3(i0 i0Var) {
        int i2 = i0Var.f14331l;
        i0Var.f14331l = i2 + 1;
        return i2;
    }

    public static void q3(int i2, int i3) {
        g gVarC = f14320v.c(i2);
        if (gVarC != null) {
            gVarC.a(i3);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void R2(int[] iArr) {
        if (this.f8513a.f8826c == 1) {
            int[] iArr2 = f14319u;
            f14316r = iArr2[o0.a(y0.f.f18056l, 0, 16)];
            f14317s = iArr2[o0.a(y0.f.f18052j, 0, 16)];
        }
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f14327h, 1);
        l0.b0.b(this.f14325f);
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        int i2 = pt.f9195c;
        if (i2 == 48) {
            otVar.f8825b = 0;
            otVar.f8826c = 0;
            otVar.f8827d = 0;
        } else if (i2 == 49) {
            otVar.f8825b = 1;
            otVar.f8826c = 1;
            otVar.f8827d = 0;
            init();
            l0.b0.a(this.f14330k);
            r3();
            y0.g.f18089d.a(this.f14332m, 1);
        }
        st.A(this.f14324e);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 23) {
            f14312n = o0.a(bArr[i2 + 3] & 255, 0, 38);
            f14314p = o0.a(bArr[i2 + 4] & 255, 0, 19);
            f14315q = o0.a(bArr[i2 + 5] & 255, 0, 19);
            return;
        }
        if (b2 != 32) {
            if (b2 == 36) {
                byte b3 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b3 >> 7) & 1);
                    st.z0(2, (b3 >> 6) & 1);
                } else {
                    st.z0(1, (b3 >> 6) & 1);
                    st.z0(2, (b3 >> 7) & 1);
                }
                st.z0(4, (b3 >> 5) & 1);
                st.z0(3, (b3 >> 4) & 1);
                st.z0(5, (b3 >> 3) & 1);
                return;
            }
            if (b2 == 41) {
                st.i(bArr[i2 + 2], bArr[i2 + 3], true, 1000);
                return;
            }
            if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            } else {
                if (b2 == 125 && (bArr[i2 + 2] & 255) == 1) {
                    int i4 = i2 + 3;
                    l0.c0.a((bArr[i4] >> 3) & 1, (bArr[i4] >> 4) & 1, 0);
                    o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i4] & 255}, null, null);
                    return;
                }
                return;
            }
        }
        byte b4 = bArr[i2 + 2];
        byte b5 = bArr[i2 + 3];
        this.f14322c = b4 & 255;
        int i5 = 0;
        while (true) {
            iArr = this.f14323d;
            if (i5 >= iArr.length) {
                break;
            }
            int i6 = this.f14322c;
            if (i6 == iArr[i5][0]) {
                if (i6 == 0) {
                    break;
                }
                this.f14321b = i5;
                break;
            }
            i5++;
        }
        if (this.f14322c == 9) {
            if ((b5 & 255) == 1) {
                int i7 = h0.c.E;
                if (i7 == 3 || i7 == 5) {
                    l0.b0.l0(26, 0);
                    l0.b0.l0(26, 1);
                    return;
                } else {
                    l0.b0.l0(18, 0);
                    l0.b0.l0(18, 1);
                    return;
                }
            }
            return;
        }
        int i8 = b5 & 255;
        if (i8 == 1) {
            if (i5 < iArr.length) {
                l0.b0.l0(iArr[i5][1], 0);
            }
        } else if (i8 == 0) {
            int i9 = this.f14321b;
            if (i9 < iArr.length && i9 != 255) {
                l0.b0.l0(iArr[i9][1], 1);
            }
            this.f14321b = 255;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f14327h);
        l0.b0.p0(this.f14328i);
        l0.b0.p0(this.f14325f);
        l0.b0.o0(this.f14330k);
        y0.g.f18089d.d(this.f14332m);
        st.r0(this.f14324e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 1) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }

    @Override // k0.nt
    public void Z2(int i2) {
        if (this.f8513a.f8825b == 1) {
            f14313o = f14318t[o0.a(i2, 0, 36)];
        }
    }

    public final void init() {
        o1.f<g> fVar = f14320v;
        fVar.f(3, new g(3, 100));
        fVar.f(4, new g(4, 100));
        fVar.f(2, new g(2, 100));
    }

    public final void r3() {
        Z2(y0.f.f18032c);
        R2(null);
    }

    public final synchronized void s3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        q3(4, f14317s);
    }

    public final synchronized void t3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        q3(3, f14316r);
    }

    public final synchronized void u3() {
        if (this.f8513a.f8825b == 0) {
            return;
        }
        q3(2, f14313o);
    }
}
