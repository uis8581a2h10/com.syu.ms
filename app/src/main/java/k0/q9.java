package k0;

/* JADX INFO: loaded from: classes2.dex */
public class q9 extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9427c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f9428d = {new int[]{1, 1}, new int[]{2, 21}, new int[]{3, 9}, new int[]{4, 64}, new int[]{5, 38}, new int[]{6, 11}, new int[]{7, 0}, new int[]{8, 13}, new int[]{17, 2}, new int[]{18, 4}, new int[]{19, 3}, new int[]{20, 7}, new int[]{21, 8}, new int[]{22, 12}, new int[]{48, 18}, new int[]{49, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f9429e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f9430f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9431g = 255;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9432h = 255;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9433i = 0;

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

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        int i2 = pt.f9191a;
        if (i2 == 65827 || i2 == 196899) {
            otVar.f8824a = new String[]{"com.syu.canbus"};
        } else if (i2 == 131363) {
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8830g = 0;
        }
        if (pt.a()) {
            int i3 = pt.f9191a;
            if (i3 == 65827 || i3 == 131363 || i3 == 196899) {
                st.A(this.f9429e);
                y0.g.f18089d.a(this.f9430f, 1);
                y0.g.f18090e.a(this.f9430f, 1);
                w0.e.f17810a.a(this.f9429e, 1);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0239, code lost:
    
        r5 = true;
     */
    @Override // k0.nt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void U2(byte[] r18, int r19, int r20) {
        /*
            Method dump skipped, instruction units count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.q9.U2(byte[], int, int):void");
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f9429e);
        y0.g.f18089d.d(this.f9430f);
        y0.g.f18090e.d(this.f9430f);
        w0.e.f17810a.d(this.f9429e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 98) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            b3(0, iArr[0]);
        } else if (i2 == 1) {
            b3(1, iArr[0]);
        } else {
            if (i2 != 2) {
                return;
            }
            b3(2, iArr[0]);
        }
    }

    public void a3(int i2) {
        this.f9431g = i2;
        boolean z2 = i2 == 1;
        if (this.f9432h != i2) {
            if (z2) {
                st.z0(1015, 1);
            } else {
                st.z0(1015, 0);
            }
        }
        this.f9432h = this.f9431g;
    }

    public final void b3(int i2, int i3) {
        if (i3 == 0) {
            this.f9433i &= 31;
        } else if (i2 == 0) {
            this.f9433i |= 32;
        } else if (i2 == 1) {
            this.f9433i |= 64;
        } else if (i2 == 2) {
            this.f9433i |= 128;
        }
        z.k.s(227, 5, 6, 0, (byte) this.f9433i);
    }
}
