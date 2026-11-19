package k0;

/* JADX INFO: loaded from: classes2.dex */
public class q2 extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f9341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f9342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f9343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f9344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f9345f;

    public static void a3(int i2) {
        if (i2 == 1) {
            e.g.g(0);
            return;
        }
        if (i2 == 2) {
            l0.b0.y(0);
            return;
        }
        if (i2 == 4) {
            e.g.t(0);
            return;
        }
        if (i2 == 8) {
            l0.b0.z(0);
            return;
        }
        if (i2 == 16) {
            e.g.k(0);
        } else if (i2 == 32) {
            l0.b0.A(0);
        } else {
            if (i2 != 64) {
                return;
            }
            l0.b0.q(0);
        }
    }

    public static void b3(int i2) {
        if (i2 == 1) {
            l0.b0.B(0);
        }
        if (i2 == 2) {
            l0.b0.W(0);
            return;
        }
        if (i2 == 4) {
            l0.b0.C(0);
            return;
        }
        if (i2 == 16) {
            l0.b0.D(0);
            return;
        }
        if (i2 == 32) {
            e.g.l(0);
            return;
        }
        if (i2 == 64) {
            e.g.h(0);
            return;
        }
        switch (i2) {
            case 8:
                l0.b0.L(0);
                break;
            case 9:
                l0.b0.r(0);
                break;
            case 10:
                e.g.d(0);
                break;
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
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4 = 8;
        if (!pt.a()) {
            if (bArr[i2 + 1] != 116) {
                return;
            }
            int i5 = bArr[i2 + 8] & 255;
            st.z0(11, (i5 >> 6) & 1);
            st.z0(12, (i5 >> 4) & 1);
            st.z0(16, (i5 >> 2) & 1);
            st.z0(15, (i5 >> 1) & 1);
            int i6 = bArr[i2 + 9] & 255;
            int i7 = (i6 & 127) >> 3;
            if (i7 < 0) {
                i4 = 0;
            } else if (i7 <= 8) {
                i4 = i7;
            }
            st.z0(21, i4);
            int i8 = i6 & 7;
            if (i8 == 0) {
                st.z0(19, 1);
                st.z0(20, 0);
                st.z0(65, 0);
                st.z0(13, 0);
            } else if (i8 == 1) {
                st.z0(19, 1);
                st.z0(20, 1);
                st.z0(65, 0);
                st.z0(13, 0);
            } else if (i8 == 2) {
                st.z0(19, 0);
                st.z0(20, 1);
                st.z0(65, 0);
                st.z0(13, 0);
            } else if (i8 == 3) {
                st.z0(19, 0);
                st.z0(20, 1);
                st.z0(65, 1);
                st.z0(13, 0);
            } else if (i8 == 4) {
                st.z0(19, 0);
                st.z0(20, 0);
                st.z0(65, 0);
                st.z0(13, 1);
            }
            st.z0(27, bArr[i2 + 10] & 255 & 31);
            return;
        }
        if ((bArr[i2] & 255) != 0) {
            f9341b = 0;
            a3(bArr[i2] & 255);
        } else {
            int i9 = i2 + 1;
            if ((bArr[i9] & 255) != 0) {
                f9341b = 1;
                b3(bArr[i9] & 255);
            } else {
                int i10 = i2 + 2;
                if ((bArr[i10] & 255 & 1) != 0) {
                    f9341b = 2;
                    b3(10);
                } else if ((bArr[i10] & 255 & 16) != 0) {
                    f9341b = 3;
                    b3(9);
                } else if (f9343d != ((bArr[i10] >> 1) & 1)) {
                    f9343d = (bArr[i10] >> 1) & 1;
                    l0.b0.s0(0);
                    l0.b0.s0(1);
                } else if (f9342c != ((bArr[i10] >> 2) & 1)) {
                    f9342c = (bArr[i10] >> 2) & 1;
                    l0.b0.r0(0);
                    l0.b0.r0(1);
                } else {
                    int i11 = i2 + 3;
                    if (f9344e != ((bArr[i11] >> 5) & 1)) {
                        f9344e = (bArr[i11] >> 5) & 1;
                        l0.b0.U(0);
                        l0.b0.U(1);
                    } else if (f9345f != ((bArr[i11] >> 6) & 1)) {
                        f9345f = (bArr[i11] >> 6) & 1;
                        l0.b0.S(0);
                        l0.b0.S(1);
                    }
                }
            }
        }
        int i12 = bArr[i2 + 6] & 255;
        st.z0(11, (i12 >> 6) & 1);
        st.z0(12, (i12 >> 4) & 1);
        st.z0(16, (i12 >> 2) & 1);
        st.z0(15, (i12 >> 1) & 1);
        int i13 = bArr[i2 + 7] & 255;
        int i14 = (i13 & 127) >> 3;
        if (i14 < 0) {
            i14 = 0;
        } else if (i14 > 8) {
            i14 = 8;
        }
        st.z0(21, i14);
        int i15 = i13 & 7;
        if (i15 == 0) {
            st.z0(19, 1);
            st.z0(20, 0);
            st.z0(65, 0);
            st.z0(13, 0);
        } else if (i15 == 1) {
            st.z0(19, 1);
            st.z0(20, 1);
            st.z0(65, 0);
            st.z0(13, 0);
        } else if (i15 == 2) {
            st.z0(19, 0);
            st.z0(20, 1);
            st.z0(65, 0);
            st.z0(13, 0);
        } else if (i15 == 3) {
            st.z0(19, 0);
            st.z0(20, 1);
            st.z0(65, 1);
            st.z0(13, 0);
        } else if (i15 == 4) {
            st.z0(19, 0);
            st.z0(20, 0);
            st.z0(65, 0);
            st.z0(13, 1);
        }
        st.z0(27, bArr[i2 + 8] & 255 & 31);
    }

    @Override // k0.nt
    public void W2() {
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
