package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class k7 extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7075c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f7076d = {new int[]{1, 34}, new int[]{2, 35}, new int[]{3, 32}, new int[]{4, 33}, new int[]{5, 29}, new int[]{6, 3}, new int[]{7, 4}, new int[]{8, 54}, new int[]{9, 12}, new int[]{10, 7}, new int[]{11, 8}, new int[]{12, 13}, new int[]{13, 18}, new int[]{14, 26}, new int[]{15, 5}, new int[]{16, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7077e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f7078f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f7079g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f7080h = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(k7.this.f7079g);
            k7.this.f7077e = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k7 k7Var = k7.this;
            int i2 = k7Var.f7077e - 1;
            k7Var.f7077e = i2;
            if (i2 <= 0) {
                l0.b0.p0(k7Var.f7079g);
                k7.this.f7077e = 5;
            } else if (u0.b.f17301a0 == 1) {
                if (pt.f9195c == 0) {
                    z.k.s(227, -124, 1, 1);
                } else {
                    z.k.s(227, -124, 1, 2);
                }
                z.k.s(227, -122, 1, 1);
                z.k.s(227, 129, 1, 48);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, 129, 1, 22);
            z.k.s(227, 129, 1, 101);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f7078f, 1);
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8824a = new String[]{"com.syu.canbus"};
            st.z(this.f7080h);
        } else {
            this.f8513a.f8824a = null;
        }
        ot otVar = this.f8513a;
        otVar.f8830g = 1;
        otVar.f8838o = 1;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 2) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 5];
            byte b5 = bArr[i2 + 6];
            int i4 = (b3 >> 3) & 1;
            if (i4 == 1) {
                st.z0(21, -1);
            } else if (i4 == 0) {
                st.z0(21, b3 & DhcpPacket.DHCP_DOMAIN_NAME);
            }
            int i5 = b3 >> 4;
            st.z0(65, i5 & 1);
            st.z0(18, (b3 >> 5) & 1);
            st.z0(20, (b3 >> 6) & 1);
            st.z0(49, (b3 >> 7) & 1);
            st.z0(77, i5 & 15);
            int i6 = i2 + 3;
            byte b6 = bArr[i6];
            int i7 = i2 + 4;
            byte b7 = bArr[i7];
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                b6 = bArr[i7];
                b7 = bArr[i6];
            }
            int i8 = (b6 >> 1) & 63;
            if (i8 == 1) {
                st.z0(27, -2);
            } else if (i8 == 0) {
                st.z0(27, -1);
            } else if (i8 == 63) {
                st.z0(27, -3);
            } else {
                st.z0(27, (i8 * 2) + (b6 & 1));
            }
            int i9 = (b7 >> 1) & 63;
            if (i9 == 1) {
                st.z0(28, -2);
            } else if (i9 == 0) {
                st.z0(28, -1);
            } else if (i9 == 63) {
                st.z0(28, -3);
            } else {
                st.z0(28, (i9 * 2) + (b7 & 1));
            }
            int i10 = b4 & 3;
            if (i10 == 1) {
                st.z0(11, 0);
            } else if (i10 == 2) {
                st.z0(11, 1);
            } else if (i10 != 3) {
                st.z0(11, 0);
            } else {
                st.z0(11, 2);
            }
            int i11 = (b4 >> 2) & 3;
            if (i11 == 0) {
                st.z0(12, 0);
            } else if (i11 == 1) {
                st.z0(12, 1);
            } else if (i11 != 3) {
                st.z0(12, 0);
            } else {
                st.z0(12, 2);
            }
            st.z0(15, (b4 >> 4) & 1);
            st.z0(14, (b4 >> 5) & 1);
            st.z0(13, (b4 >> 6) & 1);
            st.z0(16, (b4 >> 7) & 1);
            st.z0(10, b5 & 1);
            st.z0(53, (b5 >> 2) & 1);
            return;
        }
        if (b2 == 3) {
            if (pt.a()) {
                u0.d.D2(l0.c0.I0(bArr[i2 + 2] & 255));
                u0.d.E2(l0.c0.I0(bArr[i2 + 3] & 255));
                u0.d.F2(l0.c0.I0(bArr[i2 + 4] & 255));
                u0.d.G2(l0.c0.I0(bArr[i2 + 5] & 255));
                u0.d.R2(l0.c0.I0(bArr[i2 + 6] & 255));
                u0.d.S2(l0.c0.I0(bArr[i2 + 7] & 255));
                u0.d.T2(l0.c0.I0(bArr[i2 + 8] & 255));
                u0.d.U2(l0.c0.I0(bArr[i2 + 9] & 255));
                return;
            }
            return;
        }
        if (b2 == 4) {
            if (pt.a()) {
                if ((bArr[i2 + 2] & 255) == 2) {
                    st.a(1);
                    return;
                } else {
                    st.a(0);
                    return;
                }
            }
            return;
        }
        if (b2 == 6) {
            if (pt.a()) {
                byte b8 = bArr[i2 + 2];
                byte b9 = bArr[i2 + 3];
                this.f7075c = b8 & 255;
                int i12 = 0;
                while (true) {
                    iArr = this.f7076d;
                    if (i12 >= iArr.length) {
                        break;
                    }
                    int i13 = this.f7075c;
                    if (i13 == iArr[i12][0]) {
                        if (i13 == 0) {
                            break;
                        }
                        this.f7074b = i12;
                        break;
                    }
                    i12++;
                }
                if ((b9 & 255) != 0) {
                    if (i12 < iArr.length) {
                        l0.b0.l0(iArr[i12][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i12 <= iArr.length) {
                        l0.b0.l0(iArr[this.f7074b][1], 1);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (b2 == 8) {
            if (pt.a()) {
                int i14 = bArr[i2 + 3] & 255;
                u0.d.A3((i14 & 128) != 0 ? 1000 - ((((~i14) + 1) & 255) * 10) : (i14 * 10) + 1000);
                return;
            }
            return;
        }
        if (b2 == 10) {
            if (bArr[i2 + 2] == 1) {
                st.z0(55, 0);
                return;
            } else {
                st.z0(55, 1);
                return;
            }
        }
        if (b2 == 22) {
            int i15 = i2 + 3;
            int i16 = i2 + 2;
            st.z0(98, (((bArr[i15] << 8) & 65280) | (bArr[i16] & 255)) / 100);
            st.z0(1031, ((bArr[i16] & 255) | ((bArr[i15] << 8) & 65280)) / 100);
            return;
        }
        if (b2 == 36) {
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                int i17 = i2 + 2;
                st.z0(1, (bArr[i17] >> 7) & 1);
                st.z0(2, (bArr[i17] >> 6) & 1);
            } else {
                int i18 = i2 + 2;
                st.z0(1, (bArr[i18] >> 6) & 1);
                st.z0(2, (bArr[i18] >> 7) & 1);
            }
            int i19 = i2 + 2;
            st.z0(4, (bArr[i19] >> 5) & 1);
            st.z0(3, (bArr[i19] >> 4) & 1);
            st.z0(5, (bArr[i19] >> 3) & 1);
            st.z0(0, (bArr[i19] >> 2) & 1);
            return;
        }
        if (b2 == 41) {
            st.z0(17, (bArr[i2 + 6] >> 7) & 1);
            int i20 = i2 + 9;
            st.z0(29, (bArr[i20] >> 0) & 3);
            st.z0(30, (bArr[i20] >> 2) & 3);
            st.z0(31, (bArr[i20] >> 4) & 3);
            st.z0(32, (bArr[i20] >> 6) & 3);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 != 101) {
            if (b2 != 102) {
                return;
            }
            st.m(bArr[i2 + 2], bArr[i2 + 3], 48767, false, 4800);
        } else {
            int i21 = i2 + 3;
            int i22 = i2 + 2;
            st.z0(99, ((bArr[i21] << 8) & 65280) | (bArr[i22] & 255));
            st.z0(1032, (bArr[i22] & 255) | ((bArr[i21] << 8) & 65280));
        }
    }

    @Override // k0.nt
    public void W2() {
        st.q0(this.f7080h);
        u0.c.f17381m.d(this.f7078f);
        l0.b0.p0(this.f7079g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 100) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (iArr == null || iArr.length < 1) {
                return;
            }
            z.k.s(227, -124, 1, iArr[0]);
            return;
        }
        if (i2 == 1) {
            if (iArr == null || iArr.length < 2) {
                return;
            }
            z.k.s(227, -125, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 2) {
            if (iArr == null || iArr.length < 1) {
                return;
            }
            z.k.s(227, -123, 1, iArr[0]);
            return;
        }
        if (i2 == 3 && iArr != null && iArr.length >= 1) {
            z.k.s(227, -122, 1, iArr[0]);
        }
    }
}
