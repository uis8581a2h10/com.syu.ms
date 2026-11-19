package k0;

/* JADX INFO: loaded from: classes2.dex */
public class eg extends nt {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f4797q = 10;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f4798r = 10;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f4799s = 10;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f4800t = 10;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f4801u = 10;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f4802v = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4803b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[][] f4804c = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 2}, new int[]{6, 21}, new int[]{7, 76}, new int[]{8, 18}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4805d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4806e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4807f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4808g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4809h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4810i = 6;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o1.g0 f4811j = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f4812k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f4813l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f4814m = new c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte f4815n = 5;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f4816o = new d();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f4817p = new e();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            eg.c3();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            eg.b3();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            eg.a3();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 == 0) {
                z.k.s(227, 144, 1, 0);
            } else {
                l0.b0.b(eg.this.f4817p);
                eg.this.f4815n = (byte) 5;
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            eg egVar = eg.this;
            byte b2 = (byte) (egVar.f4815n - 1);
            egVar.f4815n = b2;
            if (b2 > 0) {
                z.k.s(227, 129, 1, 1);
            } else {
                l0.b0.p0(egVar.f4817p);
                eg.this.f4815n = (byte) 5;
            }
        }
    }

    public static void a3() {
        int i2 = u0.b.D;
        if (i2 == 1) {
            z.k.s(227, 144, 1, 1);
            return;
        }
        if (i2 != 10 && i2 != 4) {
            if (i2 == 5) {
                z.k.s(227, 144, 1, 3);
                return;
            } else if (i2 != 7 && i2 != 8) {
                return;
            }
        }
        z.k.s(227, 144, 1, 2);
    }

    public static void b3() {
        if (u0.b.D != 1) {
            return;
        }
        int i2 = w0.d.f17791h;
        if (i2 == 65536 || i2 == 65537 || i2 == 65538) {
            int i3 = ((w0.d.f17792i - 8750) / 10) + 1;
            z.k.s(227, 145, 4, 0, (i3 >> 8) & 255, (i3 >> 0) & 255, ((w0.d.f17793j & 255) % 6) + 1);
        } else if (i2 == 0 || i2 == 1) {
            int i4 = ((w0.d.f17792i - 522) / 9) + 1;
            z.k.s(227, 145, 4, 1, (i4 >> 8) & 255, (i4 >> 0) & 255, (w0.d.f17793j % 6) + 1);
        }
    }

    public static void c3() {
        int i2 = u0.b.D;
        if (i2 == 4) {
            int i3 = o0.e.f16789r;
            z.k.s(227, 146, 3, o0.e.B, i3 / 60, i3 % 60);
        } else if (i2 == 10 || i2 == 7 || i2 == 8) {
            int i4 = u0.b.w3;
            z.k.s(227, 146, 3, u0.b.u3, i4 / 60, i4 % 60);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f4816o, 1);
        u0.c.f17369a.a(this.f4814m, 1);
        w0.e.f17810a.a(this.f4813l, 1);
        u0.c.f17387s.a(this.f4812k, 1);
        u0.c.f17388t.a(this.f4812k, 1);
        ot otVar = this.f8513a;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 1;
        otVar.f8833j = 0;
        otVar.f8838o = 1;
        int i2 = pt.f9195c;
        if (i2 == 53) {
            otVar.f8824a = null;
        } else {
            if (i2 != 54) {
                return;
            }
            this.f4811j.a();
            e3(this.f4811j.b(1, 10), this.f4811j.b(2, 10), this.f4811j.b(3, 10), this.f4811j.b(4, 10), this.f4811j.b(5, 10), this.f4811j.b(6, 10));
            this.f8513a.f8824a = new String[]{"com.syu.canbus"};
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 1) {
            if (b2 == 31) {
                st.j(bArr[i2 + 4], bArr[i2 + 3], (bArr[i2 + 2] & 1) != 1 ? 1 : 0, 500);
                return;
            } else {
                if (b2 != 127) {
                    return;
                }
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
        }
        this.f4803b = bArr[i2 + 2] & 255;
        int i4 = 0;
        while (true) {
            iArr = this.f4804c;
            if (i4 >= iArr.length || this.f4803b == iArr[i4][0]) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 >= iArr.length || i4 == 0) {
            return;
        }
        l0.b0.l0(iArr[i4][1], 0);
        l0.b0.l0(this.f4804c[i4][1], 1);
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f4816o);
        l0.b0.p0(this.f4817p);
        u0.c.f17369a.d(this.f4814m);
        w0.e.f17810a.d(this.f4813l);
        u0.c.f17387s.d(this.f4812k);
        u0.c.f17388t.d(this.f4812k);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 6) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        e3(iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5]);
    }

    public final void e3(int i2, int i3, int i4, int i5, int i6, int i7) {
        st.z0(5, i2);
        st.z0(4, i3);
        st.z0(3, i4);
        st.z0(0, i5);
        st.z0(1, i6);
        st.z0(2, i7);
        z.k.s(227, 147, 6, i2, i3, i4, i5, i6, i7);
        f4797q = i2;
        int iB = this.f4811j.b(1, 1);
        int i8 = f4797q;
        if (iB != i8) {
            this.f4811j.g(1, i8);
        }
        f4798r = i3;
        int iB2 = this.f4811j.b(2, 1);
        int i9 = f4798r;
        if (iB2 != i9) {
            this.f4811j.g(2, i9);
        }
        f4799s = i4;
        int iB3 = this.f4811j.b(3, 1);
        int i10 = f4799s;
        if (iB3 != i10) {
            this.f4811j.g(3, i10);
        }
        f4800t = i5;
        int iB4 = this.f4811j.b(4, 1);
        int i11 = f4800t;
        if (iB4 != i11) {
            this.f4811j.g(4, i11);
        }
        f4801u = i6;
        int iB5 = this.f4811j.b(5, 1);
        int i12 = f4801u;
        if (iB5 != i12) {
            this.f4811j.g(5, i12);
        }
        f4802v = i7;
        int iB6 = this.f4811j.b(6, 1);
        int i13 = f4802v;
        if (iB6 != i13) {
            this.f4811j.g(6, i13);
        }
    }
}
