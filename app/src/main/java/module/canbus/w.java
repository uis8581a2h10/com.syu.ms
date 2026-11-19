package module.canbus;

import android.os.SystemProperties;
import k0.nt;
import k0.ot;
import k0.pt;
import k0.st;
import o1.o0;

/* JADX INFO: loaded from: classes2.dex */
public class w extends nt {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f14930k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f14933n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f14934o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14938c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f14939d = {new int[]{17, 2}, new int[]{18, 4}, new int[]{19, 3}, new int[]{20, 7}, new int[]{21, 8}, new int[]{22, 12}, new int[]{48, 18}, new int[]{49, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f14940e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f14941f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f14942g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14943h = 100;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f14944i = new f();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14945j = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Runnable f14931l = new d();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Runnable f14932m = new e();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f14935p = {0, 3, 6, 9, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32, 34, 36, 38, 40, 42, 44, 46, 48, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final o1.f<g> f14936q = new o1.f<>();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.e0.a();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.e0.j();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w.this.l3();
        }
    }

    public class d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(w.f14932m);
            w.f14930k = 5;
        }
    }

    public class e implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            int i2 = w.f14930k - 1;
            w.f14930k = i2;
            if (i2 <= 0) {
                l0.b0.p0(w.f14932m);
                w.f14930k = 5;
            } else if (u0.b.f17301a0 == 1) {
                z.k.s(227, 4, 226, 0);
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.a()) {
                if (w.this.f14943h > 100) {
                    w.e3(w.this);
                    if (w.this.f14945j == w.this.f14943h / 100) {
                        w.this.f14945j = 0;
                        return;
                    }
                }
                int i2 = u0.b.f17301a0;
                int i3 = u0.b.f17315f;
                int i4 = y0.f.f18050i;
                if (i2 == 0 || i3 == 0 || i4 == 1) {
                    int unused = w.f14934o = w.f14935p[0];
                } else {
                    int unused2 = w.f14934o = w.f14935p[o0.a(y0.f.f18032c, 0, 36)];
                }
                if (w.this.f8513a.f8825b != 1 || w.f14933n == w.f14934o) {
                    return;
                }
                w.this.l3();
            }
        }
    }

    public static class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14952c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f14953d;

        public g(int i2, int i3) {
            this.f14950a = i2;
            this.f14953d = i3;
        }

        public synchronized void a(int i2) {
            this.f14951b = i2;
            if (!this.f14952c) {
                this.f14952c = true;
                o1.k.a().postDelayed(this, this.f14953d);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            z.k.s(227, 5, 132, this.f14950a, this.f14951b);
            this.f14952c = false;
        }
    }

    public static /* synthetic */ int e3(w wVar) {
        int i2 = wVar.f14945j;
        wVar.f14945j = i2 + 1;
        return i2;
    }

    public static void j3(int i2, int i3) {
        g gVarC = f14936q.c(i2);
        if (gVarC != null) {
            gVarC.a(i3);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        st.A(this.f14940e);
        o1.y yVar = y0.g.f18089d;
        yVar.a(this.f14941f, 1);
        y0.g.f18090e.a(this.f14941f, 1);
        w0.e.f17810a.a(this.f14940e, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8832i = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        if (pt.f9195c == 1) {
            otVar.f8825b = 1;
            if (pt.a()) {
                init();
                l0.b0.a(this.f14944i);
                k3();
                yVar.a(this.f14942g, 1);
            }
        }
        u0.c.f17381m.a(f14931l, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == 18) {
            if (pt.a()) {
                int i4 = bArr[i2 + 2] & 255;
                this.f14938c = i4;
                int i5 = 0;
                while (true) {
                    iArr = this.f14939d;
                    if (i5 >= iArr.length) {
                        break;
                    }
                    int i6 = this.f14938c;
                    if (i6 == iArr[i5][0]) {
                        if (i6 == 0) {
                            break;
                        }
                        this.f14937b = i5;
                        break;
                    }
                    i5++;
                }
                if (i4 != 0) {
                    if (i5 < iArr.length) {
                        l0.b0.l0(iArr[i5][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i7 = this.f14937b;
                    if (i7 < iArr.length && i7 != 255) {
                        l0.b0.l0(iArr[i7][1], 1);
                    }
                    this.f14937b = 255;
                    return;
                }
            }
            return;
        }
        if (b2 == 51) {
            st.z0(11, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
            st.z0(12, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
            st.z0(13, ((bArr[i2 + 6] & 255) << 8) | (bArr[i2 + 7] & 255));
            st.z0(14, bArr[i2 + 8] & 255);
            return;
        }
        if (b2 == 36) {
            byte b3 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 7) & 1);
                st.z0(2, (b3 >> 6) & 1);
            } else {
                st.z0(1, (b3 >> 6) & 1);
                st.z0(2, (b3 >> 7) & 1);
            }
            st.z0(3, (b3 >> 4) & 1);
            st.z0(4, (b3 >> 5) & 1);
            st.z0(5, (b3 >> 3) & 1);
            st.z0(0, (b3 >> 2) & 1);
            return;
        }
        if (b2 == 37) {
            st.z0(7, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
            st.z0(8, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
            st.z0(9, ((bArr[i2 + 6] & 255) << 8) | (bArr[i2 + 7] & 255));
            st.z0(10, (bArr[i2 + 9] & 255) | ((bArr[i2 + 8] & 255) << 8));
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 != 49) {
            return;
        }
        st.z0(15, bArr[i2 + 2] & 255);
        st.z0(16, bArr[i2 + 3] & 255);
        st.z0(17, bArr[i2 + 4] & 255);
        st.z0(18, bArr[i2 + 5] & 255);
        int i8 = i2 + 6;
        st.z0(19, bArr[i8] & 255);
        int i9 = i2 + 7;
        st.z0(20, (bArr[i9] >> 0) & 1);
        st.z0(21, (bArr[i9] >> 7) & 1);
        f14933n = o0.a(bArr[i8] & 255, 0, 63);
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f14940e);
        o1.y yVar = y0.g.f18089d;
        yVar.d(this.f14941f);
        y0.g.f18090e.d(this.f14941f);
        w0.e.f17810a.d(this.f14940e);
        l0.b0.o0(this.f14944i);
        u0.c.f17381m.d(f14931l);
        l0.b0.p0(f14932m);
        yVar.d(this.f14942g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 22) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 5, 132, iArr[0], iArr[1]);
    }

    @Override // k0.nt
    public void Z2(int i2) {
        if (pt.a() && this.f8513a.f8825b == 1) {
            f14934o = f14935p[o0.a(i2, 0, 36)];
        }
    }

    public final void init() {
        f14936q.f(7, new g(7, 100));
    }

    public final void k3() {
        Z2(y0.f.f18032c);
    }

    public final synchronized void l3() {
        if (this.f8513a.f8825b == 0) {
            return;
        }
        int i2 = f14933n;
        int i3 = f14934o;
        if (i2 < i3) {
            i2++;
        } else if (i2 > i3) {
            i2--;
        }
        j3(7, i2);
    }
}
