package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class xh extends nt {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f12179l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12181c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12182d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 12}, new int[]{6, 2}, new int[]{7, 18}, new int[]{8, 26}, new int[]{9, 13}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12183e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12184f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o1.g0 f12185g = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12186h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12187i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12188j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f12189k = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            xh xhVar = xh.this;
            int i2 = xhVar.f12188j;
            if (i2 > 0) {
                xhVar.f12188j = i2 - 1;
            }
            if (xhVar.f12188j <= 0) {
                l0.b0.p0(xhVar.f12189k);
                st.a(0);
                a.i.a0(500L);
                u0.d.I3(23, 1);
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
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8832i = 0;
        otVar.f8830g = 1;
        otVar.f8838o = 1;
        if (pt.f9195c == 74) {
            this.f12185g.a();
            b3(this.f12185g.b(1, 0));
        }
        u0.c.f17381m.a(l0.c0.f13064n, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == -1) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 32) {
            if (pt.f9195c != 74) {
                return;
            }
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f12181c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f12182d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f12181c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f12180b = i4;
                    break;
                }
                i4++;
            }
            if ((b4 & 255) != 0) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                    return;
                }
                return;
            } else {
                int i6 = this.f12180b;
                if (i6 < iArr.length && i6 != 255) {
                    l0.b0.l0(iArr[i6][1], 1);
                }
                this.f12180b = 255;
                return;
            }
        }
        if (b2 == 82) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            if (b5 != 1 && b5 == 2) {
                int[] iArr2 = new int[1];
                iArr2[0] = b6 != 1 ? 0 : 1;
                st.z0(8, iArr2);
                return;
            }
            return;
        }
        if (b2 != 125) {
            return;
        }
        int i7 = bArr[i2 + 2] & 255;
        if (i7 == 1) {
            if (pt.f9195c == 74 && f12179l == 1) {
                int i8 = i2 + 3;
                int i9 = (bArr[i8] >> 3) & 1;
                this.f12183e = i9;
                int i10 = (bArr[i8] >> 4) & 1;
                this.f12184f = i10;
                if (i9 == 1 || i10 == 1) {
                    u0.d.I3(23, 0);
                    st.a(1);
                    this.f12188j = 3;
                    l0.b0.p0(this.f12189k);
                } else {
                    l0.b0.b(this.f12189k);
                }
            }
            if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                int i11 = i2 + 3;
                l0.c0.b((bArr[i11] >> 3) & 1, (bArr[i11] >> 4) & 1, 0);
                return;
            } else {
                int i12 = i2 + 3;
                l0.c0.a((bArr[i12] >> 3) & 1, (bArr[i12] >> 4) & 1, 0);
                return;
            }
        }
        if (i7 == 3) {
            int i13 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
            st.z0(1031, i13);
            o1.x.C(pt.f9201f, 1049, new int[]{1, i13}, null, null);
            return;
        }
        if (i7 != 5) {
            if (i7 == 8) {
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                return;
            } else {
                if (i7 != 10) {
                    return;
                }
                st.z0(1032, (bArr[i2 + 3] & 255) | (65280 & (bArr[i2 + 4] << 8)));
                return;
            }
        }
        int i14 = bArr[i2 + 3] & 255;
        if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
            st.z0(2, (i14 >> 6) & 1);
            st.z0(1, (i14 >> 7) & 1);
        } else {
            st.z0(2, (i14 >> 7) & 1);
            st.z0(1, (i14 >> 6) & 1);
        }
        st.z0(4, (i14 >> 5) & 1);
        st.z0(3, (i14 >> 4) & 1);
        st.z0(5, (i14 >> 3) & 1);
        st.z0(0, (i14 >> 2) & 1);
    }

    @Override // k0.nt
    public void W2() {
        this.f12185g.j();
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 9) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0 && iArr != null) {
            if (iArr[0] == 1) {
                b3(iArr[1]);
            }
            z.k.s(227, 131, 2, iArr[0], iArr[1]);
        }
    }

    public final void b3(int i2) {
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 > 1) {
            i2 = 1;
        }
        f12179l = i2;
        st.z0(7, i2);
        int iB = this.f12185g.b(1, 0);
        int i3 = f12179l;
        if (iB != i3) {
            this.f12185g.g(1, i3);
        }
    }
}
