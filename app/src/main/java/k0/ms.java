package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class ms extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8149c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8150d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 26}, new int[]{9, 0}, new int[]{10, 1}, new int[]{11, 6}, new int[]{12, 24}, new int[]{13, 54}, new int[]{14, 5}, new int[]{15, 63}, new int[]{16, 18}, new int[]{17, 2}, new int[]{18, 62}, new int[]{20, 13}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8151e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f8152f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8153g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f8154h = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(ms.this.f8154h);
            ms.this.f8151e = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ms msVar = ms.this;
            int i2 = msVar.f8151e - 1;
            msVar.f8151e = i2;
            if (i2 <= 0) {
                l0.b0.p0(msVar.f8154h);
                ms.this.f8151e = 6;
            } else {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 144, 2, 48, 0);
                }
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f8152f, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 1;
        otVar.f8835l = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8839p = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 41) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], false, 4352);
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 65) {
            int i4 = i2 + 2;
            st.z0(98, (bArr[i4] >> 6) & 3);
            st.z0(99, (bArr[i4] >> 4) & 3);
            st.z0(100, (bArr[i4] >> 2) & 3);
            st.z0(101, (bArr[i4] >> 0) & 3);
            int i5 = i2 + 3;
            st.z0(102, (bArr[i5] >> 7) & 1);
            st.z0(103, (bArr[i5] >> 0) & 127);
            int i6 = i2 + 4;
            st.z0(104, (bArr[i6] >> 7) & 1);
            st.z0(105, (bArr[i6] >> 5) & 3);
            st.z0(106, (bArr[i6] >> 3) & 3);
            st.z0(107, (bArr[i6] >> 2) & 1);
            st.z0(108, (bArr[i6] >> 0) & 3);
            int i7 = i2 + 5;
            st.z0(109, (bArr[i7] >> 6) & 1);
            st.z0(110, (bArr[i7] >> 5) & 1);
            st.z0(111, (bArr[i7] >> 4) & 1);
            st.z0(112, (bArr[i7] >> 3) & 1);
            st.z0(113, (bArr[i7] >> 2) & 1);
            st.z0(114, (bArr[i7] >> 0) & 3);
            int i8 = i2 + 6;
            st.z0(115, (bArr[i8] >> 4) & 3);
            st.z0(116, (bArr[i8] >> 2) & 3);
            st.z0(117, (bArr[i8] >> 0) & 3);
            return;
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f8149c = b3 & 255;
                int i9 = 0;
                while (true) {
                    iArr = this.f8150d;
                    if (i9 < iArr.length) {
                        int i10 = this.f8149c;
                        if (i10 != iArr[i9][0]) {
                            i9++;
                        } else if (i10 != 0) {
                            this.f8148b = i9;
                        }
                    }
                }
                int i11 = b4 & 255;
                if (i11 == 0) {
                    if (i11 == 0) {
                        int i12 = this.f8148b;
                        if (i12 < iArr.length && i12 != 255) {
                            l0.b0.l0(iArr[i12][1], 1);
                        }
                        this.f8148b = 255;
                    }
                } else if (i9 < iArr.length) {
                    l0.b0.l0(iArr[i9][1], 0);
                }
                break;
            case 33:
                int i13 = bArr[i2 + 2] & 255;
                int i14 = i2 + 3;
                int i15 = bArr[i14] & 255;
                int i16 = i2 + 4;
                int i17 = bArr[i16] & 255;
                int i18 = i2 + 5;
                int i19 = bArr[i18] & 255;
                int i20 = i2 + 6;
                byte b5 = bArr[i20];
                st.z0(10, (i13 >> 7) & 1);
                st.z0(11, (i13 >> 6) & 1);
                st.z0(12, (i13 >> 5) & 1);
                st.z0(13, (i13 >> 4) & 1);
                st.z0(16, (i13 >> 3) & 1);
                st.z0(15, (i13 >> 1) & 1);
                st.z0(18, (i15 >> 7) & 1);
                st.z0(19, (i15 >> 6) & 1);
                st.z0(20, (i15 >> 5) & 1);
                st.z0(21, bArr[i14] & DhcpPacket.DHCP_DOMAIN_NAME);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i17 = bArr[i18] & 255;
                    i19 = bArr[i16] & 255;
                }
                if (i17 == 0) {
                    st.z0(27, -2);
                } else if (i17 == 31) {
                    st.z0(27, -3);
                } else if (i17 < 6 || i17 > 26) {
                    st.z0(27, -1);
                } else {
                    st.z0(27, (i17 * 5) + 140);
                }
                if (i19 == 0) {
                    st.z0(28, -2);
                } else if (i19 == 31) {
                    st.z0(28, -3);
                } else if (i19 < 6 || i19 > 26) {
                    st.z0(28, -1);
                } else {
                    st.z0(28, (i19 * 5) + 140);
                }
                st.z0(76, (bArr[i20] >> 4) & 1);
                st.z0(79, (bArr[i20] >> 3) & 1);
                int i21 = i2 + 7;
                st.z0(29, (bArr[i21] >> 4) & 15);
                st.z0(30, (bArr[i21] >> 0) & 15);
                break;
            case 34:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2]));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3]));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4]));
                u0.d.U2(l0.c0.E0(bArr[i2 + 5]));
                break;
            case 35:
                int i22 = i2 + 2;
                int i23 = bArr[i22] & 255;
                int i24 = i2 + 3;
                int i25 = bArr[i24] & 255;
                int i26 = i2 + 4;
                int i27 = bArr[i26] & 255;
                int i28 = i2 + 5;
                int i29 = 255 & bArr[i28];
                if (u0.b.f17342o == 0) {
                    if (l0.c0.f13057g != i23 || l0.c0.f13058h != i25 || l0.c0.f13059i != i27 || l0.c0.f13060j != i29) {
                        if (i23 != 0 || i25 != 0 || i27 != 0 || i29 != 0) {
                            u0.d.C2(1);
                        } else if (u0.b.f17345p == 1) {
                            l0.c0.f13061k = 2;
                            l0.b0.b(l0.c0.f13062l);
                        }
                    }
                    l0.c0.f13057g = i23;
                    l0.c0.f13058h = i25;
                    l0.c0.f13059i = i27;
                    l0.c0.f13060j = i29;
                }
                u0.d.D2(l0.c0.E0(bArr[i22]));
                u0.d.E2(l0.c0.E0(bArr[i24]));
                u0.d.F2(l0.c0.E0(bArr[i26]));
                u0.d.G2(l0.c0.E0(bArr[i28]));
                break;
            case 36:
                int i30 = bArr[i2 + 2] & 255;
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (i30 >> 6) & 1);
                    st.z0(1, (i30 >> 7) & 1);
                } else {
                    st.z0(2, (i30 >> 7) & 1);
                    st.z0(1, (i30 >> 6) & 1);
                }
                st.z0(4, (i30 >> 5) & 1);
                st.z0(3, (i30 >> 4) & 1);
                st.z0(5, (i30 >> 3) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f8152f);
        l0.b0.p0(this.f8154h);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 118) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 2) {
            z.k.s(227, 199, 6, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5]);
            return;
        }
        if (i2 != 1005) {
            return;
        }
        a.f.p().t(LogType.CANBUS, "FinalCanbus.C_CAMERA_MODE  ==  " + iArr[0]);
        if (iArr.length > 0) {
            z.k.s(227, -125, 1, iArr[0] + 1);
        }
    }
}
