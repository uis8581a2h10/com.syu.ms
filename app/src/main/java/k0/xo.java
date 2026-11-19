package k0;

import android.content.Intent;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class xo extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12260c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12261d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 2}, new int[]{6, 12}, new int[]{7, 18}, new int[]{8, 18}, new int[]{9, 26}, new int[]{10, 34}, new int[]{11, 35}, new int[]{13, 29}, new int[]{16, 6}, new int[]{17, 7}, new int[]{18, 8}, new int[]{19, 31}, new int[]{20, 30}, new int[]{21, 24}, new int[]{22, 1}, new int[]{24, 0}, new int[]{25, 13}};

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f8513a.f8824a = new String[]{"com.syu.canbus"};
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        ot otVar = this.f8513a;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8832i = 0;
        otVar.f8835l = 1;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 10) {
            st.j(bArr[i2 + 3], bArr[i2 + 4], (bArr[i2 + 2] & 1) != 1 ? 1 : 0, 480);
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (b2) {
            case 1:
                int i4 = i2 + 2;
                u0.d.C2((bArr[i4] >> 5) & 1);
                st.a((bArr[i4] >> 6) & 1);
                break;
            case 2:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f12260c = b3 & 255;
                int i5 = 0;
                while (true) {
                    iArr = this.f12261d;
                    if (i5 < iArr.length) {
                        int i6 = this.f12260c;
                        if (i6 != iArr[i5][0]) {
                            i5++;
                        } else if (i6 != 0) {
                            this.f12259b = i5;
                        }
                    }
                }
                switch (this.f12260c) {
                    case 17:
                        for (int i7 = 0; i7 < (b4 & 255); i7++) {
                            l0.b0.l0(7, 0);
                        }
                        l0.b0.l0(7, 1);
                        break;
                    case 18:
                        for (int i8 = 0; i8 < (b4 & 255); i8++) {
                            l0.b0.l0(8, 0);
                        }
                        l0.b0.l0(8, 1);
                        break;
                    case 19:
                        for (int i9 = 0; i9 < (b4 & 255); i9++) {
                            l0.b0.l0(31, 0);
                        }
                        l0.b0.l0(31, 1);
                        break;
                    case 20:
                        for (int i10 = 0; i10 < (b4 & 255); i10++) {
                            l0.b0.l0(30, 0);
                        }
                        l0.b0.l0(30, 1);
                        break;
                    default:
                        int i11 = b4 & 255;
                        if (i11 == 1) {
                            if (i5 < iArr.length) {
                                l0.b0.l0(iArr[i5][1], 0);
                            }
                        } else if (i11 == 0) {
                            int i12 = this.f12259b;
                            if (i12 < iArr.length && i12 != 255) {
                                l0.b0.l0(iArr[i12][1], 1);
                            }
                            this.f12259b = 255;
                        }
                        break;
                }
                break;
            case 3:
                int i13 = bArr[i2 + 2] & 255;
                int i14 = bArr[i2 + 3] & 255;
                st.z0(10, (i13 >> 7) & 1);
                st.z0(11, (i13 >> 6) & 1);
                st.z0(12, (i13 >> 5) & 1);
                st.z0(13, (i13 >> 4) & 1);
                st.z0(26, (i13 >> 3) & 1);
                st.z0(62, (i13 >> 2) & 1);
                st.z0(65, (i13 >> 1) & 1);
                st.z0(16, (i13 >> 0) & 1);
                st.z0(18, (i14 >> 7) & 1);
                st.z0(19, (i14 >> 6) & 1);
                st.z0(20, (i14 >> 5) & 1);
                st.z0(49, (i14 >> 4) & 1);
                st.z0(21, i14 & 15);
                int i15 = i2 + 4;
                int i16 = bArr[i15] & 255;
                int i17 = i2 + 5;
                int i18 = bArr[i17] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i16 = bArr[i17] & 255;
                    i18 = bArr[i15] & 255;
                }
                if (i16 == 0) {
                    st.z0(27, -2);
                } else if (i16 == 255) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, i16);
                }
                if (i18 == 0) {
                    st.z0(28, -2);
                } else if (i18 == 255) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, i18);
                }
                int i19 = i2 + 6;
                st.z0(98, (bArr[i19] >> 5) & 1);
                st.z0(99, (bArr[i19] >> 4) & 1);
                st.z0(100, (bArr[i19] >> 2) & 1);
                st.z0(101, (bArr[i19] >> 1) & 1);
                st.z0(53, (bArr[i19] >> 3) & 1);
                st.z0(37, (bArr[i19] >> 0) & 1);
                int i20 = i2 + 7;
                st.z0(29, (bArr[i20] >> 6) & 3);
                st.z0(31, (bArr[i20] >> 4) & 3);
                st.z0(30, (bArr[i20] >> 2) & 3);
                st.z0(32, (bArr[i20] >> 0) & 3);
                int i21 = i2 + 8;
                st.z0(22, (bArr[i21] >> 7) & 1);
                st.z0(23, (bArr[i21] >> 6) & 1);
                st.z0(24, (bArr[i21] >> 5) & 1);
                st.z0(50, (bArr[i21] >> 4) & 1);
                st.z0(25, bArr[i21] & DhcpPacket.DHCP_DOMAIN_NAME);
                int i22 = i2 + 9;
                st.z0(102, (bArr[i22] >> 7) & 1);
                st.z0(103, (bArr[i22] >> 6) & 1);
                st.z0(104, (bArr[i22] >> 5) & 1);
                st.z0(105, (bArr[i22] >> 4) & 1);
                st.z0(106, (bArr[i22] >> 3) & 1);
                st.z0(107, (bArr[i22] >> 2) & 1);
                st.z0(108, (bArr[i22] >> 1) & 1);
                st.z0(109, (bArr[i22] >> 0) & 1);
                break;
            case 4:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.E0(bArr[i2 + 15] & 255));
                break;
            case 5:
                int i23 = i2 + 2;
                int i24 = bArr[i23] & 255;
                int i25 = i2 + 3;
                int i26 = bArr[i25] & 255;
                int i27 = i2 + 4;
                int i28 = bArr[i27] & 255;
                int i29 = i2 + 5;
                int i30 = bArr[i29] & 255;
                if (i24 == 0 && i26 == 0 && i28 == 0 && i30 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i24 || l0.c0.f13058h != i26 || l0.c0.f13059i != i28 || l0.c0.f13060j != i30) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i24;
                l0.c0.f13058h = i26;
                l0.c0.f13059i = i28;
                l0.c0.f13060j = i30;
                u0.d.D2(l0.c0.E0(bArr[i23] & 255));
                u0.d.E2(l0.c0.E0(bArr[i25] & 255));
                u0.d.F2(l0.c0.E0(bArr[i27] & 255));
                u0.d.G2(l0.c0.E0(bArr[i29] & 255));
                break;
            case 6:
                byte b5 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b5 >> 7) & 1);
                    st.z0(2, (b5 >> 6) & 1);
                } else {
                    st.z0(1, (b5 >> 6) & 1);
                    st.z0(2, (b5 >> 7) & 1);
                }
                st.z0(4, (b5 >> 5) & 1);
                st.z0(3, (b5 >> 4) & 1);
                st.z0(5, (b5 >> 3) & 1);
                st.z0(0, (b5 >> 2) & 1);
                break;
            case 7:
                int i31 = i2 + 2;
                st.z0(110, (bArr[i31] >> 7) & 1);
                st.z0(111, (bArr[i31] >> 6) & 1);
                st.z0(112, (bArr[i31] >> 5) & 1);
                st.z0(113, (bArr[i31] >> 4) & 1);
                st.z0(114, (bArr[i31] >> 3) & 1);
                st.z0(115, (bArr[i31] >> 2) & 1);
                if (((bArr[i31] >> 7) & 1) == 1 || ((bArr[i31] >> 6) & 1) == 1 || ((bArr[i31] >> 5) & 1) == 1 || ((bArr[i31] >> 4) & 1) == 1) {
                    if (!st.j0().equals("com.syu.carinfo.wc.ruijie15.LZBinliTianyueCarAirSet")) {
                        try {
                            if (!st.j0().equals("com.syu.carinfo.wc.ruijie15.LZBinliTianyueCarAirSet")) {
                                Intent intent = new Intent();
                                intent.setClassName("com.syu.canbus", "com.syu.carinfo.wc.ruijie15.LZBinliTianyueCarAirSet");
                                intent.addCategory(Intent.CATEGORY_DEFAULT);
                                intent.setFlags(268435456);
                                App.c().startActivity(intent);
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                } else if (st.j0().equals("com.syu.carinfo.wc.ruijie15.LZBinliTianyueCarAirSet")) {
                    l0.b0.l0(6, 0);
                    l0.b0.l0(6, 1);
                }
                if ((((bArr[i31] >> 3) & 1) == 1 || ((bArr[i31] >> 2) & 1) == 1) && !o1.u.a0()) {
                    o1.u.z();
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 116) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 255, 1, iArr[0]);
        } else if (i2 == 2) {
            z.k.s(227, 167, 5, iArr[0], iArr[1], iArr[2], iArr[3]);
        } else {
            if (i2 != 3) {
                return;
            }
            z.k.s(227, 168, 2, iArr[0], iArr[1]);
        }
    }
}
