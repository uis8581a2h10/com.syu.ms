package k0;

import android.drm.DrmManagerClient;
import android.net.dhcp.DhcpPacket;
import android.os.Process;
import android.os.SystemProperties;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class tg extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10632c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f10633d = {new int[]{1, 7}, new int[]{4, 8}, new int[]{7, 3}, new int[]{8, 68}, new int[]{10, 4}, new int[]{11, 67}, new int[]{12, 18}, new int[]{13, 18}, new int[]{14, 38}, new int[]{15, 38}, new int[]{16, 2}, new int[]{17, 2}, new int[]{18, 26}, new int[]{19, 13}, new int[]{20, 13}, new int[]{21, 5}, new int[]{22, 5}, new int[]{23, 6}, new int[]{24, 6}, new int[]{25, 12}, new int[]{26, 25}, new int[]{27, 25}, new int[]{28, -1}, new int[]{29, 26}, new int[]{30, 18}, new int[]{31, 62}, new int[]{32, 12}, new int[]{33, -1}, new int[]{34, -1}, new int[]{35, -1}, new int[]{36, -1}, new int[]{37, -1}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10634e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f10635f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f10636g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f10637h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10638i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10639j = 255;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10640k = 255;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f10641l = new d();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o1.u.S("com.syu.fourcamera2")) {
                return;
            }
            SystemProperties.getInt("persist.lsec.fourcamera2.show", 0);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (st.l0()) {
                return;
            }
            int[] iArr = new int[4];
            iArr[0] = 227;
            iArr[1] = 9;
            iArr[2] = 1;
            iArr[3] = u0.b.f17342o == 1 ? 96 : 0;
            z.k.s(iArr);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 118, 7, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, (byte) time.second, (((byte) time.weekDay) & DhcpPacket.DHCP_DOMAIN_NAME) | 224);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            tg.this.f10638i = u0.b.f17354s0;
            if (tg.this.f10638i > 360.0f) {
                tg.d3(tg.this, 360.0f);
            }
            if (tg.this.f10638i < 0.0f) {
                tg.d3(tg.this, 360.0f);
                tg tgVar = tg.this;
                tgVar.f10638i = 360.0f - Math.abs(tgVar.f10638i);
            }
            if ((tg.this.f10638i <= 22.5d && tg.this.f10638i >= 0.0f) || (tg.this.f10638i >= 337.5d && tg.this.f10638i <= 360.0f)) {
                tg.this.f10640k = 0;
            } else if (tg.this.f10638i > 22.5d && tg.this.f10638i < 67.5d) {
                tg.this.f10640k = 1;
            } else if (tg.this.f10638i >= 67.5d && tg.this.f10638i <= 112.5d) {
                tg.this.f10640k = 2;
            } else if (tg.this.f10638i > 112.5d && tg.this.f10638i < 157.5d) {
                tg.this.f10640k = 3;
            } else if (tg.this.f10638i >= 157.5d && tg.this.f10638i <= 202.5d) {
                tg.this.f10640k = 4;
            } else if (tg.this.f10638i > 202.5d && tg.this.f10638i < 247.5d) {
                tg.this.f10640k = 5;
            } else if (tg.this.f10638i >= 247.5d && tg.this.f10638i <= 292.5d) {
                tg.this.f10640k = 6;
            } else if (tg.this.f10638i <= 292.5d || tg.this.f10638i >= 337.5d) {
                tg.this.f10640k = 15;
            } else {
                tg.this.f10640k = 7;
            }
            if (tg.this.f10640k != tg.this.f10639j) {
                z.k.s(227, 202, 4, (int) tg.this.f10638i, (int) ((tg.this.f10638i * 10.0f) % 10.0f), 0, 128);
                tg tgVar2 = tg.this;
                tgVar2.f10639j = tgVar2.f10640k;
            }
        }
    }

    public static /* synthetic */ float d3(tg tgVar, float f2) {
        float f3 = tgVar.f10638i % f2;
        tgVar.f10638i = f3;
        return f3;
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (iArr == null || iArr.length < 2) {
            return;
        }
        switch (iArr[0]) {
            case 33:
                if (iArr[1] == 0) {
                    if (pt.f9203g[10] == 1) {
                        a3(1);
                    }
                } else if (pt.f9203g[10] == 0) {
                    a3(21);
                }
                break;
            case 34:
                if (iArr[1] == 0) {
                    if (pt.f9203g[11] == 1) {
                        a3(23);
                    }
                } else if (pt.f9203g[11] == 0) {
                    a3(23);
                }
                break;
            case 35:
                if (iArr[1] == 0) {
                    if (pt.f9203g[13] == 1) {
                        a3(21);
                    }
                } else if (pt.f9203g[13] == 0) {
                    a3(21);
                }
                break;
            case 36:
                if (iArr[1] == 0) {
                    if (pt.f9203g[65] == 1) {
                        a3(19);
                    }
                } else if (pt.f9203g[65] == 0) {
                    a3(19);
                }
                break;
            case 37:
                if (iArr[1] == 0) {
                    if (pt.f9203g[16] == 1) {
                        a3(20);
                    }
                } else if (pt.f9203g[16] == 0) {
                    a3(20);
                }
                break;
            case 38:
                if (iArr[1] == 0) {
                    if (pt.f9203g[12] == 1) {
                        a3(25);
                    }
                } else if (pt.f9203g[12] == 0) {
                    a3(25);
                }
                break;
            case 39:
                int i2 = pt.f9203g[21];
                int i3 = iArr[1];
                if (i3 == -2) {
                    a3(9);
                    break;
                } else if (i3 == -1) {
                    a3(10);
                    break;
                }
                break;
            case 41:
                if (iArr[1] == 0) {
                    a3(2);
                } else {
                    a3(3);
                }
                break;
            case 42:
                if (iArr[1] == 0) {
                    a3(4);
                } else {
                    a3(5);
                }
                break;
        }
    }

    @Override // k0.nt
    public void S2() {
        st.z0(1029, 1);
        int i2 = pt.f9191a;
        if (i2 == 6750647 || i2 == 12976567 || i2 == 12517832 || i2 == 15663558 || i2 == 8061381 || i2 == 2556359) {
            this.f8513a.f8832i = 1;
        } else if (i2 == 3735991) {
            this.f8513a.f8832i = 0;
        }
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        o1.h.f16860a.a(this.f10641l, 1);
        u0.c.f17374f.a(this.f10636g, 1);
        st.A(this.f10637h);
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.y(this.f10635f);
        this.f8513a.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42, 68};
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b2 = bArr[i2];
        if (b2 == 2) {
            int i8 = bArr[i2 + 2] & 255;
            int i9 = bArr[i2 + 3] & 255;
            int i10 = bArr[i2 + 4] & 255;
            int i11 = bArr[i2 + 5] & 255;
            int i12 = i9 & 31;
            st.z0(21, i12);
            if (i12 == 0) {
                return;
            }
            st.z0(10, (i8 >> 7) & 1);
            st.z0(11, (i8 >> 6) & 1);
            st.z0(13, (i8 >> 4) & 1);
            st.z0(12, (i8 >> 2) & 1);
            st.z0(16, (i8 >> 1) & 1);
            st.z0(14, i8 & 1);
            st.z0(55, (i9 >> 7) & 1);
            st.z0(65, (i9 >> 5) & 1);
            st.z0(49, (i10 >> 7) & 1);
            st.z0(18, (i10 >> 6) & 1);
            st.z0(20, (i10 >> 5) & 1);
            st.z0(19, (i10 >> 4) & 1);
            int i13 = (i10 >> 3) & 1;
            st.z0(37, i13);
            int i14 = i11 & 255;
            if (i14 == 0) {
                st.z0(27, -2);
            } else if (i14 == 255) {
                st.z0(27, -3);
            } else if (i13 != 0) {
                st.z0(27, i14 * 10);
            } else if (i14 < 18 || i14 > 32) {
                st.z0(27, -1);
            } else {
                st.z0(27, i14 * 10);
            }
            st.z0(28, -1);
            st.z0(99, bArr[i2 + 6]);
            int i15 = i2 + 7;
            st.z0(100, bArr[i15]);
            byte b3 = bArr[i15];
            byte b4 = bArr[i15];
            u0.d.A3(0);
            int i16 = (bArr[i2 + 9] << 8) | (bArr[i2 + 10] & DhcpPacket.DHCP_DOMAIN_NAME);
            st.z0(101, i16);
            st.z0(Process.NFC_UID, i16);
            int i17 = i2 + 12;
            int i18 = ((bArr[i2 + 11] & 240) << 4) | bArr[i17];
            st.z0(102, i18);
            st.z0(1028, i18);
            st.z0(103, bArr[i17] & 8);
            st.z0(104, (bArr[i17] >> 3) & 8);
        }
        if (b2 == 23) {
            int i19 = bArr[i2 + 2] & 255;
            int i20 = (i19 >> 7) & 1;
            if (u0.b.f17342o == 0) {
                if (i20 != 0) {
                    if (!o1.u.T(a.b.O)) {
                        st.t();
                    }
                } else if (o1.u.T(a.b.O)) {
                    st.f();
                }
            }
            if (((i19 >> 6) & 1) != 0) {
                st.a(1);
                return;
            } else {
                st.a(0);
                return;
            }
        }
        if (b2 == 25) {
            int i21 = i2 + 2;
            st.z0(118, (bArr[i21] >> 0) & 3);
            st.z0(119, (bArr[i21] >> 2) & 1);
            st.z0(120, (bArr[i21] >> 3) & 1);
            st.z0(122, bArr[i2 + 3] & 255);
            st.z0(121, bArr[i21] & 255);
            return;
        }
        if (b2 == 32) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            this.f10632c = b5 & 255;
            int i22 = 0;
            while (true) {
                iArr = this.f10633d;
                if (i22 >= iArr.length) {
                    break;
                }
                int i23 = this.f10632c;
                if (i23 == iArr[i22][0]) {
                    if (i23 == 0) {
                        break;
                    }
                    this.f10631b = i22;
                    break;
                }
                i22++;
            }
            int i24 = this.f10632c;
            if (i24 == 12) {
                if ((b6 & 255) == 1) {
                    int i25 = h0.c.E;
                    if (i25 == 3 || i25 == 5) {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                        return;
                    } else {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                        return;
                    }
                }
                return;
            }
            switch (i24) {
                case 33:
                    if (st.l0() && (b6 & 255) == 1) {
                        if (!o1.u.S("com.syu.fourcamera2")) {
                            c.f.e().c(590);
                        } else {
                            c.f.e().c(614);
                        }
                        break;
                    }
                    break;
                case 34:
                    if (st.l0() && (b6 & 255) == 1) {
                        c.f.e().c(591);
                        break;
                    }
                    break;
                case 35:
                    if (st.l0() && (b6 & 255) == 1) {
                        c.f.e().c(592);
                        break;
                    }
                    break;
                case 36:
                    if (st.l0() && (b6 & 255) == 1) {
                        c.f.e().c(595);
                        break;
                    }
                    break;
                case 37:
                    if (st.l0() && (b6 & 255) == 1) {
                        c.f.e().c(596);
                        break;
                    }
                    break;
                default:
                    int i26 = b6 & 255;
                    if (i26 != 1) {
                        if (i26 == 0) {
                            int i27 = this.f10631b;
                            if (i27 < iArr.length) {
                                i4 = 255;
                                if (i27 != 255) {
                                    l0.b0.l0(iArr[i27][1], 1);
                                }
                            } else {
                                i4 = 255;
                            }
                            this.f10631b = i4;
                        }
                    } else if (i22 < iArr.length) {
                        l0.b0.l0(iArr[i22][1], 0);
                    }
                    break;
            }
        }
        if (b2 == 36) {
            byte b7 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b7 >> 7) & 1);
                st.z0(2, (b7 >> 6) & 1);
            } else {
                st.z0(1, (b7 >> 6) & 1);
                st.z0(2, (b7 >> 7) & 1);
            }
            st.z0(3, (b7 >> 4) & 1);
            st.z0(4, (b7 >> 5) & 1);
            st.z0(5, (b7 >> 3) & 1);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 125) {
            int i28 = bArr[i2 + 2] & 255;
            if (i28 != 1) {
                if (i28 != 3) {
                    return;
                }
                int i29 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i29);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i29}, null, null);
                return;
            }
            if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                int i30 = i2 + 3;
                l0.c0.b((bArr[i30] >> 3) & 1, (bArr[i30] >> 4) & 1, 0);
                return;
            } else {
                int i31 = i2 + 3;
                l0.c0.a((bArr[i31] >> 3) & 1, (bArr[i31] >> 4) & 1, 0);
                return;
            }
        }
        if (b2 == 6) {
            st.z0(106, bArr[i2 + 2] & 255);
            return;
        }
        if (b2 == 7) {
            int i32 = i2 + 2;
            byte b8 = bArr[i32];
            byte b9 = bArr[i2 + 3];
            st.z0(116, bArr[i32] & 255);
            st.z0(107, (b8 >> 7) & 1);
            st.z0(108, (b8 >> 6) & 1);
            st.z0(109, (b8 >> 3) & 1);
            st.z0(110, (b8 >> 2) & 1);
            st.z0(111, (b9 << 7) & 1);
            st.z0(112, (b9 << 6) & 1);
            return;
        }
        if (b2 == 20) {
            byte b10 = bArr[i2 + 2];
            byte b11 = bArr[i2 + 3];
            byte b12 = bArr[i2 + 4];
            byte b13 = bArr[i2 + 5];
            byte b14 = bArr[i2 + 6];
            byte b15 = bArr[i2 + 7];
            st.z0(105, b10);
            st.z0(101, (b11 & 255) | ((b12 & DhcpPacket.DHCP_DOMAIN_NAME) << 8));
            st.z0(102, ((b12 >> 4) & 15) | ((b13 & 255) << 4));
            st.z0(103, b14 & 7);
            st.z0(104, (b14 >> 3) & 7);
            st.z0(113, (b14 >> 6) & 1);
            st.z0(114, (b14 >> 7) & 1);
            st.z0(115, b15 & 7);
            return;
        }
        if (b2 == 21) {
            int i33 = i2 + 2;
            int i34 = (bArr[i33] >> 7) & 1;
            st.z0(Process.MEDIA_UID, bArr[i33] & DhcpPacket.DHCP_DOMAIN_NAME);
            if (this.f10634e != i34) {
                this.f10634e = i34;
                if (i34 != 0) {
                    st.a(1);
                    return;
                } else {
                    st.a(0);
                    return;
                }
            }
            return;
        }
        if (b2 == 29) {
            int i35 = bArr[i2 + 2] & 255;
            int i36 = bArr[i2 + 3] & 255;
            int i37 = bArr[i2 + 4] & 255;
            int i38 = bArr[i2 + 5] & 255;
            if (i35 == 0 && i36 == 0 && i37 == 0 && i38 == 0) {
                u0.d.C2(0);
            } else if ((l0.c0.f13057g != i35 || l0.c0.f13058h != i36 || l0.c0.f13059i != i37 || l0.c0.f13060j != i38) && u0.b.f17342o == 0) {
                u0.d.C2(1);
                l0.c0.f13061k = 4;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i35;
            l0.c0.f13058h = i36;
            l0.c0.f13059i = i37;
            l0.c0.f13060j = i38;
            u0.d.D2(l0.c0.E0(i35 & 255));
            u0.d.E2(l0.c0.E0(i36 & 255));
            u0.d.F2(l0.c0.E0(i37 & 255));
            u0.d.G2(l0.c0.E0(i38 & 255));
            return;
        }
        if (b2 == 30) {
            byte b16 = bArr[i2 + 2];
            byte b17 = bArr[i2 + 3];
            byte b18 = bArr[i2 + 4];
            byte b19 = bArr[i2 + 5];
            u0.d.R2(l0.c0.E0(b16 & 255));
            u0.d.S2(l0.c0.E0(b17 & 255));
            u0.d.T2(l0.c0.E0(b18 & 255));
            u0.d.U2(l0.c0.E0(b19 & 255));
            return;
        }
        switch (b2) {
            case 39:
                if (pt.f9191a != 8061381) {
                    st.z0(124, bArr[i2 + 2] & 255);
                    st.z0(125, bArr[i2 + 3] & 255);
                    st.z0(126, bArr[i2 + 4] & 255);
                    st.z0(127, bArr[i2 + 5] & 255);
                    st.z0(128, bArr[i2 + 6] & 255);
                    st.z0(129, bArr[i2 + 7] & 255);
                    st.z0(130, bArr[i2 + 8] & 255);
                    st.z0(131, bArr[i2 + 9] & 255);
                    st.z0(132, bArr[i2 + 10] & 255);
                    st.z0(133, bArr[i2 + 11] & 255);
                    st.z0(169, bArr[i2 + 12] & 255);
                    st.z0(170, bArr[i2 + 13] & 255);
                    st.z0(171, bArr[i2 + 14] & 255);
                    st.z0(172, bArr[i2 + 15] & 255);
                    st.z0(173, bArr[i2 + 16] & 255);
                    st.z0(174, bArr[i2 + 17] & 255);
                } else {
                    st.z0(146, bArr[i2 + 2] & 255);
                    int i39 = i2 + 3;
                    st.z0(147, (bArr[i39] >> 7) & 1);
                    st.z0(148, (bArr[i39] >> 6) & 1);
                    int i40 = i2 + 4;
                    st.z0(149, (bArr[i40] >> 7) & 1);
                    st.z0(150, (bArr[i40] >> 6) & 1);
                    st.z0(151, (bArr[i40] >> 5) & 1);
                    st.z0(152, (bArr[i40] >> 4) & 1);
                    st.z0(153, (bArr[i40] >> 3) & 1);
                    st.z0(154, (bArr[i40] >> 2) & 1);
                    int i41 = i2 + 5;
                    st.z0(155, (bArr[i41] >> 6) & 3);
                    st.z0(156, (bArr[i41] >> 5) & 1);
                    st.z0(157, (bArr[i41] >> 3) & 3);
                    st.z0(158, (bArr[i41] >> 2) & 1);
                    st.z0(159, bArr[i2 + 6] & 255);
                    st.z0(160, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
                    st.z0(161, bArr[i2 + 9] & 255);
                    st.z0(162, bArr[i2 + 10] & 255);
                    st.z0(163, bArr[i2 + 11] & 255);
                    st.z0(164, bArr[i2 + 12] & 255);
                    st.z0(165, bArr[i2 + 13] & 255);
                    int i42 = i2 + 14;
                    st.z0(166, (bArr[i42] >> 7) & 1);
                    st.z0(167, (bArr[i42] >> 5) & 3);
                    st.z0(168, (bArr[i42] >> 3) & 3);
                }
                break;
            case 40:
                int i43 = bArr[i2 + 2] & 255;
                int i44 = bArr[i2 + 3] & 255;
                int i45 = bArr[i2 + 4] & 255;
                int i46 = bArr[i2 + 5] & 255;
                int i47 = bArr[i2 + 6] & 255;
                int i48 = bArr[i2 + 7] & 255;
                int i49 = bArr[i2 + 8] & 255;
                int i50 = bArr[i2 + 9] & 255;
                int i51 = i44 & 15;
                st.z0(21, i51);
                if (i51 != 0) {
                    st.z0(10, (i43 >> 7) & 1);
                    st.z0(11, (i43 >> 6) & 1);
                    st.z0(12, (i43 >> 5) & 1);
                    st.z0(53, (i43 >> 4) & 1);
                    st.z0(13, (i43 >> 3) & 1);
                    st.z0(14, (i43 >> 2) & 1);
                    st.z0(65, (i43 >> 1) & 1);
                    st.z0(16, i43 & 1);
                    st.z0(18, (i44 >> 7) & 1);
                    st.z0(19, (i44 >> 6) & 1);
                    st.z0(20, (i44 >> 5) & 1);
                    if (i45 == 0) {
                        i5 = -2;
                    } else if (i45 != 31) {
                        i5 = (i45 < 1 || i45 > 29) ? -1 : ((i45 - 1) * 5) + 180;
                    } else {
                        i5 = -3;
                    }
                    st.z0(27, i5);
                    if (i46 == 0) {
                        i6 = -2;
                    } else if (i46 != 31) {
                        i6 = (i46 < 1 || i46 > 29) ? -1 : ((i46 - 1) * 5) + 180;
                    } else {
                        i6 = -3;
                    }
                    st.z0(28, i6);
                    st.z0(49, (i47 >> 7) & 1);
                    st.z0(67, (i47 >> 2) & 1);
                    st.z0(38, (i47 >> 1) & 1);
                    st.z0(37, (i47 >> 0) & 1);
                    u0.d.A3((((i48 & 255) * 5) - 400) + 1000);
                    if (i49 == 0) {
                        i7 = -2;
                    } else if (i49 != 31) {
                        i7 = (i49 < 1 || i49 > 29) ? -1 : ((i49 - 1) * 5) + 180;
                    } else {
                        i7 = -3;
                    }
                    st.z0(40, i7);
                    st.z0(42, (i50 >> 7) & 1);
                    st.z0(46, (i50 >> 6) & 1);
                    st.z0(47, (i50 >> 5) & 1);
                    st.z0(43, (i50 >> 4) & 1);
                    st.z0(44, i50 & 15);
                    int i52 = i2 + 10;
                    st.z0(29, (bArr[i52] >> 4) & 15);
                    st.z0(30, (bArr[i52] >> 0) & 15);
                    break;
                }
                break;
            case 41:
                st.i(bArr[i2 + 2], bArr[i2 + 3], false, 7799);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        o1.h.f16860a.d(this.f10641l);
        st.r0(this.f10637h);
        u0.c.f17374f.d(this.f10636g);
        l0.b0.p0(l0.c0.f13065o);
        st.p0(this.f10635f);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 176) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (T2(iArr, 2)) {
                z.k.s(227, 224, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 1) {
            if (T2(iArr, 1)) {
                z.k.s(227, 121, 1, iArr[0]);
                return;
            }
            return;
        }
        if (i2 == 3) {
            if (T2(iArr, 1)) {
                z.k.s(227, 120, 1, iArr[0]);
                return;
            }
            return;
        }
        if (i2 == 4) {
            if (T2(iArr, 2)) {
                z.k.s(227, 130, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 5) {
            if (T2(iArr, 2)) {
                z.k.s(227, 117, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (T2(iArr, 1)) {
                z.k.s(227, 116, 1, iArr[0]);
            }
        } else {
            if (i2 == 7) {
                st.z0(175, iArr[0]);
                return;
            }
            if (i2 == 1016 && T2(iArr, 1)) {
                int[] iArr2 = new int[4];
                iArr2[0] = 227;
                iArr2[1] = 9;
                iArr2[2] = 1;
                iArr2[3] = iArr[0] == 1 ? 128 : 0;
                z.k.s(iArr2);
            }
        }
    }

    public final void a3(int i2) {
        z.k.s(227, -32, 2, i2, 1);
        a.i.a0(100L);
        z.k.s(227, -32, 2, i2, 0);
    }
}
