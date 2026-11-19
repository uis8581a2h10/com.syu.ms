package k0;

/* JADX INFO: loaded from: classes2.dex */
public class ka extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7093c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f7094d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 12}, new int[]{7, 2}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f7095e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f7096f = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.h();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.C0();
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        if (pt.a()) {
            y0.g.f18089d.a(this.f7096f, 1);
            y0.g.f18090e.a(this.f7096f, 1);
            w0.e.f17810a.a(this.f7095e, 1);
            u0.c.f17369a.a(this.f7095e, 1);
            u0.c.f17387s.a(this.f7095e, 1);
            u0.c.f17388t.a(this.f7095e, 1);
            l0.b0.b(this.f7095e);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        if (bArr[i2] == 1 && pt.a()) {
            byte b2 = bArr[i2 + 2];
            byte b3 = bArr[i2 + 3];
            this.f7093c = b2 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f7094d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f7093c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f7092b = i4;
                    break;
                }
                i4++;
            }
            if ((b3 & 255) != 0) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                }
            } else if (i4 <= iArr.length) {
                l0.b0.l0(iArr[this.f7092b][1], 1);
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        if (pt.a()) {
            y0.g.f18089d.d(this.f7096f);
            y0.g.f18090e.d(this.f7096f);
            w0.e.f17810a.d(this.f7095e);
            w0.e.f17814e.d(this.f7095e);
            u0.c.f17369a.d(this.f7095e);
            u0.c.f17387s.d(this.f7095e);
            u0.c.f17388t.d(this.f7095e);
            l0.b0.p0(this.f7095e);
        }
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
