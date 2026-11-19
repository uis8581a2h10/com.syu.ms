package k0;

/* JADX INFO: loaded from: classes2.dex */
public class cl extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4156c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4157d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{8, 3}, new int[]{9, 4}, new int[]{12, 2}, new int[]{15, 29}, new int[]{16, 6}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f4158e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4159f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4160g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f4161h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f4162i = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o != 1) {
                cl.this.Y2(1009, 0);
                return;
            }
            cl clVar = cl.this;
            if (clVar.f4159f != 0) {
                clVar.Y2(1009, 2);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(cl.this.f4162i);
            cl clVar = cl.this;
            clVar.f4160g = 5;
            clVar.f4159f = 0;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            cl clVar = cl.this;
            int i2 = clVar.f4160g - 1;
            clVar.f4160g = i2;
            if (i2 > 0) {
                int i3 = u0.b.f17301a0;
            } else {
                l0.b0.p0(clVar.f4162i);
                cl.this.f4160g = 5;
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f4161h, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8838o = 0;
        otVar.f8838o = 0;
        u0.c.f17374f.a(this.f4158e, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 != 17) {
            return;
        }
        byte b3 = bArr[i2 + 4];
        byte b4 = bArr[i2 + 5];
        this.f4156c = b3 & 255;
        int i4 = 0;
        while (true) {
            iArr = this.f4157d;
            if (i4 >= iArr.length) {
                break;
            }
            int i5 = this.f4156c;
            if (i5 == iArr[i4][0]) {
                if (i5 == 0) {
                    break;
                }
                this.f4155b = i4;
                break;
            }
            i4++;
        }
        int i6 = b4 & 255;
        if (i6 == 1) {
            if (i4 < iArr.length) {
                l0.b0.l0(iArr[i4][1], 0);
            }
        } else if (i6 == 0) {
            int i7 = this.f4155b;
            if (i7 < iArr.length && i7 != 255) {
                l0.b0.l0(iArr[i7][1], 1);
            }
            this.f4155b = 255;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f4161h);
        l0.b0.p0(this.f4162i);
        u0.c.f17374f.d(this.f4158e);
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
            this.f4159f = iArr[0];
            z.k.s(227, 2, -3, iArr[0], iArr[1]);
        } else if (i2 == 1003 && iArr != null && iArr.length > 0 && u0.b.f17342o == 1) {
            z.k.s(227, 2, -3, this.f4159f, 0);
        }
    }
}
