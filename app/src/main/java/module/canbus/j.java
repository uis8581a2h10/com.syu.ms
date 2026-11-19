package module.canbus;

import k0.nt;
import k0.ot;
import k0.pt;
import k0.st;
import o1.o0;

/* JADX INFO: loaded from: classes2.dex */
public class j extends nt {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f14343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f14344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f14345j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f14346k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f14347l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f14348m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f14349n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f14350o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f14351p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f14352q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f14353r = {0, 3, 6, 9, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32, 34, 36, 38, 40, 42, 44, 46, 48, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f14354s = {10, 12, 13, 14, 15, 16, 17, 18, 19, 20, 22};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f14355t = {8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final o1.f<b> f14356u = new o1.f<>();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final o1.y f14357v = new o1.y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14359c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f14360d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, -1}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, -1}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 2}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14361e = 200;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f14362f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14363g = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.a()) {
                if (j.this.f14361e > 100) {
                    j.e3(j.this);
                    if (j.this.f14363g == j.this.f14361e / 100) {
                        j.this.f14363g = 0;
                        return;
                    }
                }
                int i2 = u0.b.f17301a0;
                int i3 = u0.b.f17315f;
                int i4 = y0.f.f18050i;
                if (i2 == 0 || i3 == 0 || i4 == 1) {
                    int unused = j.f14344i = j.f14353r[0];
                } else {
                    int unused2 = j.f14344i = j.f14353r[o0.a(y0.f.f18032c, 0, 36)];
                }
                if (j.this.f8513a.f8825b == 1 && j.f14343h != j.f14344i) {
                    j.this.C3();
                }
                if (j.this.f8513a.f8827d == 1) {
                    if (j.f14345j != j.f14347l) {
                        j.this.z3();
                    }
                    if (j.f14346k != j.f14348m) {
                        j.this.B3();
                    }
                }
                if (j.this.f8513a.f8826c == 1) {
                    if (j.f14349n != j.f14351p) {
                        j.this.A3();
                    }
                    if (j.f14350o != j.f14352q) {
                        j.this.y3();
                    }
                }
            }
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14367c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f14368d;

        public b(int i2, int i3) {
            this.f14365a = i2;
            this.f14368d = i3;
        }

        public synchronized void a(int i2) {
            this.f14366b = i2;
            if (!this.f14367c) {
                this.f14367c = true;
                o1.k.a().postDelayed(this, this.f14368d);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            z.k.s(227, 2, 173, this.f14365a, this.f14366b);
            this.f14367c = false;
        }
    }

    public static /* synthetic */ int e3(j jVar) {
        int i2 = jVar.f14363g;
        jVar.f14363g = i2 + 1;
        return i2;
    }

    public static void w3(int i2, int i3) {
        b bVarC = f14356u.c(i2);
        if (bVarC != null) {
            bVarC.a(i3);
        }
    }

    public final synchronized void A3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        w3(3, f14351p);
    }

    public final synchronized void B3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        w3(6, f14348m);
    }

    public final synchronized void C3() {
        if (this.f8513a.f8825b == 0) {
            return;
        }
        w3(1, f14344i);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void N2() {
        if (pt.f9195c != 1) {
            return;
        }
        y0.f.C0 = 10;
    }

    @Override // k0.nt
    public void P2(int[] iArr) {
        if (pt.a() && this.f8513a.f8827d == 1) {
            int[] iArr2 = f14354s;
            int[] iArr3 = y0.f.f18033c0;
            f14347l = iArr2[o0.a(iArr3[0] >> 1, 0, 10)];
            f14348m = iArr2[o0.a(iArr3[2] >> 1, 0, 10)];
        }
    }

    @Override // k0.nt
    public void R2(int[] iArr) {
        if (pt.a() && this.f8513a.f8826c == 1) {
            int[] iArr2 = f14355t;
            f14351p = iArr2[o0.a(y0.f.f18056l, 0, 16)];
            f14352q = iArr2[o0.a(y0.f.f18052j, 0, 16)];
        }
    }

    @Override // k0.nt
    public void S2() {
        if (pt.f9195c != 1) {
            ot otVar = this.f8513a;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8828e = 0;
            otVar.f8829f = 0;
            otVar.f8830g = 0;
            otVar.f8825b = 0;
            otVar.f8826c = 0;
            otVar.f8827d = 0;
            otVar.f8838o = 0;
        } else {
            ot otVar2 = this.f8513a;
            otVar2.f8824a = new String[]{"com.syu.canbus"};
            otVar2.f8828e = 0;
            otVar2.f8829f = 0;
            otVar2.f8830g = 0;
            otVar2.f8825b = 1;
            otVar2.f8826c = 1;
            otVar2.f8827d = 1;
            otVar2.f8838o = 0;
            if (pt.a()) {
                init();
                l0.b0.a(this.f14362f);
                x3();
            }
        }
        if (pt.a()) {
            st.A(l0.g0.f13093e);
            w0.e.f17810a.a(l0.g0.f13093e, 1);
            w0.e.f17814e.a(l0.g0.f13093e, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == -90) {
            if (pt.a()) {
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                byte b5 = bArr[i2 + 4];
                byte b6 = bArr[i2 + 5];
                byte b7 = bArr[i2 + 7];
                f14343h = o0.a(b3 & 255, 0, 63);
                f14349n = o0.a(b5 & 255, 8, 24);
                f14350o = o0.a(b4 & 255, 8, 24);
                f14345j = o0.a(b6 & 255, 8, 24);
                f14346k = o0.a(b7 & 255, 8, 24);
                return;
            }
            return;
        }
        if (b2 == 114 && pt.a()) {
            this.f14359c = bArr[i2 + 4] & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f14360d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f14359c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f14358b = i4;
                    break;
                }
                i4++;
            }
            if (this.f14359c != 0) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                }
            } else {
                int i6 = this.f14358b;
                if (i6 < iArr.length && i6 != 255) {
                    l0.b0.l0(iArr[i6][1], 1);
                }
                this.f14358b = 255;
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(l0.g0.f13093e);
        w0.e.f17810a.d(l0.g0.f13093e);
        w0.e.f17814e.d(l0.g0.f13093e);
        l0.b0.o0(this.f14362f);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            v3(129);
        } else if (i2 == 1) {
            v3(130);
        } else {
            if (i2 != 2) {
                return;
            }
            v3(131);
        }
    }

    @Override // k0.nt
    public void Z2(int i2) {
        if (pt.a() && this.f8513a.f8825b == 1) {
            f14344i = f14353r[o0.a(i2, 0, 36)];
        }
    }

    public final void init() {
        o1.f<b> fVar = f14356u;
        fVar.f(3, new b(3, 100));
        fVar.f(2, new b(2, 100));
        fVar.f(4, new b(4, 100));
        fVar.f(6, new b(6, 100));
        fVar.f(1, new b(1, 100));
    }

    public final void v3(int i2) {
        z.k.s(227, 13, -46, (byte) i2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
    }

    public final void x3() {
        Z2(y0.f.f18032c);
        P2(null);
        R2(null);
    }

    public final synchronized void y3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        w3(2, f14352q);
    }

    public final synchronized void z3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        w3(4, f14347l);
    }
}
