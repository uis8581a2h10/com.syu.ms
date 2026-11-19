package k0;

/* JADX INFO: loaded from: classes2.dex */
public class z7 extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12778c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12779d = {new int[]{17, 2}, new int[]{18, 4}, new int[]{19, 3}, new int[]{20, 7}, new int[]{21, 8}, new int[]{22, 12}, new int[]{48, 18}, new int[]{49, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f12780e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f12781f = new b();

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
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        if (pt.a()) {
            st.A(this.f12780e);
            y0.g.f18089d.a(this.f12781f, 1);
            y0.g.f18090e.a(this.f12781f, 1);
            w0.e.f17810a.a(this.f12780e, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == 16) {
            if (pt.a()) {
                l0.f0.b(bArr[i2 + 2], bArr[i2 + 4], bArr[i2 + 5]);
                return;
            }
            return;
        }
        if (b2 == 41) {
            st.m(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, 7744, false, 5680);
            return;
        }
        if (b2 == 50) {
            if (pt.a()) {
                int i4 = bArr[i2 + 2] & 255;
                int i5 = bArr[i2 + 3] & 255;
                u0.d.R2(l0.e0.o(bArr[i2 + 4], i4, i5));
                u0.d.S2(l0.e0.o(bArr[i2 + 5], i4, i5));
                u0.d.T2(l0.e0.o(bArr[i2 + 6], i4, i5));
                u0.d.U2(l0.e0.o(bArr[i2 + 7], i4, i5));
                return;
            }
            return;
        }
        if (b2 == 18) {
            if (pt.a()) {
                int i6 = bArr[i2 + 2] & 255;
                this.f12778c = i6;
                int i7 = 0;
                while (true) {
                    iArr = this.f12779d;
                    if (i7 >= iArr.length) {
                        break;
                    }
                    int i8 = this.f12778c;
                    if (i8 == iArr[i7][0]) {
                        if (i8 == 0) {
                            break;
                        }
                        this.f12777b = i7;
                        break;
                    }
                    i7++;
                }
                if (i6 != 0) {
                    if (i7 < iArr.length) {
                        l0.b0.l0(iArr[i7][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i7 <= iArr.length) {
                        l0.b0.l0(iArr[this.f12777b][1], 1);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (b2 != 19) {
            return;
        }
        int i9 = bArr[i2 + 2] & 255;
        int i10 = bArr[i2 + 5] & 255 & 15;
        if (i9 == 0) {
            st.z0(27, -2);
        } else if (i9 == 254) {
            st.z0(27, -1);
        } else if (i9 == 255) {
            st.z0(27, -3);
        } else {
            st.z0(27, i9);
            st.z0(55, i10);
        }
        int i11 = bArr[i2 + 3] & 255;
        st.z0(12, (i11 >> 7) & 1);
        st.z0(65, (i11 >> 6) & 1);
        st.z0(16, (i11 >> 5) & 1);
        st.z0(20, (i11 >> 4) & 1);
        st.z0(19, (i11 >> 3) & 1);
        st.z0(13, (i11 >> 2) & 1);
        st.z0(52, (i11 >> 1) & 1);
        st.z0(11, (i11 >> 0) & 1);
        st.z0(21, bArr[i2 + 4] & 255 & 15);
        if (pt.a()) {
            l0.f0.g(bArr[i2 + 7]);
        }
    }

    @Override // k0.nt
    public void W2() {
        if (pt.a()) {
            st.r0(this.f12780e);
            y0.g.f18089d.d(this.f12781f);
            y0.g.f18090e.d(this.f12781f);
            w0.e.f17810a.d(this.f12780e);
        }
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
    }
}
