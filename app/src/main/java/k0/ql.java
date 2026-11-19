package k0;

/* JADX INFO: loaded from: classes2.dex */
public class ql extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9624b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f9625c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f9626d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f9627e = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(ql.this.f9626d);
            ql.this.f9624b = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ql qlVar = ql.this;
            int i2 = qlVar.f9624b - 1;
            qlVar.f9624b = i2;
            if (i2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(qlVar.f9626d);
                ql.this.f9624b = 5;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 5) {
                z.k.s(227, 139, 2, 1, 1);
                z.k.s(227, 139, 2, 2, 1);
            } else {
                z.k.s(227, 139, 2, 1, 0);
                z.k.s(227, 139, 2, 2, 0);
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8832i = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(this.f9627e, 1);
        u0.c.f17369a.a(this.f9627e, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
        } else {
            if (b2 != 106) {
                return;
            }
            int i4 = i2 + 2;
            st.z0(1, (bArr[i4] >> 0) & 1);
            st.z0(2, (bArr[i4] >> 1) & 1);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17369a.d(this.f9627e);
        u0.c.f17381m.d(this.f9627e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 3) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 1) {
                return;
            }
            z.k.s(227, 139, 2, iArr[0], iArr[1]);
        }
    }
}
