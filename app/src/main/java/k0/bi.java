package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class bi extends nt {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f3680l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3684e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o1.g0 f3681b = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3682c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3683d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3685f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f3686g = {new int[]{0, -1}, new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 12}, new int[]{6, 2}, new int[]{7, 18}, new int[]{8, 26}, new int[]{9, 21}, new int[]{10, 25}, new int[]{17, 7}, new int[]{18, 8}, new int[]{19, 5}, new int[]{20, 54}, new int[]{33, 7}, new int[]{34, 8}, new int[]{35, 29}, new int[]{36, 33}, new int[]{37, 32}, new int[]{38, 3}, new int[]{39, 4}, new int[]{40, 55}, new int[]{41, 1}, new int[]{42, 25}, new int[]{43, 64}, new int[]{44, 9}, new int[]{45, 18}, new int[]{46, 58}, new int[]{47, 38}, new int[]{48, 9}, new int[]{49, 29}, new int[]{136, 13}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3687h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3688i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f3689j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f3690k = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bi.this.f3688i++;
            if (o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                bi biVar = bi.this;
                if (biVar.f3688i % 2 == 0) {
                    if (biVar.f3687h) {
                        z.k.s(227, 144, 2, 125, 8);
                    } else {
                        z.k.s(227, 144, 2, 41, 0);
                    }
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            switch (pt.f9195c) {
                case 43:
                    z.k.s(227, -18, 2, 3, 1);
                    break;
                case 44:
                    z.k.s(227, -18, 2, 3, 2);
                    break;
                case 45:
                    z.k.s(227, -18, 2, 3, 3);
                    break;
                case 46:
                    z.k.s(227, -18, 2, 3, 4);
                    break;
            }
        }
    }

    @Override // k0.nt
    public void S2() {
        this.f3681b.a();
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8838o = 1;
        b3(this.f3681b.b(1, 0));
        st.A(this.f3690k);
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        l0.b0.a(this.f3689j);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == -1) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
        }
        if (b2 == 41) {
            if (this.f3687h) {
                return;
            }
            st.i(bArr[i2 + 3], bArr[i2 + 2], false, 5500);
            return;
        }
        if (b2 == 82) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            if (b3 == 1) {
                int[] iArr2 = new int[1];
                iArr2[0] = b4 != 1 ? 0 : 1;
                st.z0(98, iArr2);
                return;
            }
            if (b3 == 0) {
                int[] iArr3 = new int[1];
                iArr3[0] = b4 != 1 ? 0 : 1;
                st.z0(112, iArr3);
                return;
            }
            if (b3 == 2) {
                int[] iArr4 = new int[1];
                iArr4[0] = b4 != 1 ? 0 : 1;
                st.z0(113, iArr4);
                return;
            }
            if (b3 == 3) {
                int[] iArr5 = new int[1];
                iArr5[0] = b4 != 1 ? 0 : 1;
                st.z0(114, iArr5);
                return;
            }
            if (b3 == 4) {
                int[] iArr6 = new int[1];
                iArr6[0] = b4 != 1 ? 0 : 1;
                st.z0(115, iArr6);
                return;
            }
            if (b3 == 5) {
                int[] iArr7 = new int[1];
                iArr7[0] = b4 != 1 ? 0 : 1;
                st.z0(116, iArr7);
                return;
            }
            if (b3 == 6) {
                int[] iArr8 = new int[1];
                iArr8[0] = b4 != 1 ? 0 : 1;
                st.z0(117, iArr8);
                return;
            }
            if (b3 == 7) {
                int[] iArr9 = new int[1];
                iArr9[0] = b4 != 1 ? 0 : 1;
                st.z0(118, iArr9);
                return;
            }
            if (b3 == 8) {
                int[] iArr10 = new int[1];
                iArr10[0] = b4 != 1 ? 0 : 1;
                st.z0(119, iArr10);
                return;
            }
            if (b3 == 9) {
                int[] iArr11 = new int[1];
                iArr11[0] = b4 != 1 ? 0 : 1;
                st.z0(120, iArr11);
                return;
            }
            if (b3 == 10) {
                st.z0(121, b4);
                return;
            }
            if (b3 == 11) {
                st.z0(122, b4);
                return;
            }
            if (b3 == 12) {
                st.z0(123, b4);
                return;
            }
            if (b3 == 13) {
                st.z0(124, b4);
                return;
            }
            if (b3 == 14) {
                st.z0(125, b4);
                return;
            }
            if (b3 == 15) {
                st.z0(126, b4);
                return;
            }
            if (b3 == 16) {
                int[] iArr12 = new int[1];
                iArr12[0] = b4 != 1 ? 0 : 1;
                st.z0(127, iArr12);
                return;
            }
            if (b3 == 17) {
                int[] iArr13 = new int[1];
                iArr13[0] = b4 != 1 ? 0 : 1;
                st.z0(128, iArr13);
                return;
            }
            if (b3 == 18) {
                st.z0(129, b4);
                return;
            }
            if (b3 == 19) {
                int[] iArr14 = new int[1];
                iArr14[0] = b4 != 1 ? 0 : 1;
                st.z0(130, iArr14);
                return;
            }
            if (b3 == 20) {
                int[] iArr15 = new int[1];
                iArr15[0] = b4 != 1 ? 0 : 1;
                st.z0(131, iArr15);
                return;
            }
            if (b3 == 21) {
                st.z0(132, b4);
                return;
            }
            if (b3 == 22) {
                st.z0(133, b4);
                return;
            }
            if (b3 == 23) {
                int[] iArr16 = new int[1];
                iArr16[0] = b4 != 1 ? 0 : 1;
                st.z0(134, iArr16);
                return;
            } else if (b3 == 24) {
                int[] iArr17 = new int[1];
                iArr17[0] = b4 != 1 ? 0 : 1;
                st.z0(135, iArr17);
                return;
            } else {
                if (b3 == 25) {
                    int[] iArr18 = new int[1];
                    iArr18[0] = b4 != 1 ? 0 : 1;
                    st.z0(136, iArr18);
                    return;
                }
                return;
            }
        }
        if (b2 == 125) {
            int i7 = bArr[i2 + 2] & 255;
            if (i7 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i8 = i2 + 3;
                    l0.c0.b((bArr[i8] >> 3) & 1, (bArr[i8] >> 4) & 1, 0);
                    return;
                } else {
                    int i9 = i2 + 3;
                    l0.c0.a((bArr[i9] >> 3) & 1, (bArr[i9] >> 4) & 1, 0);
                    return;
                }
            }
            if (i7 == 3) {
                int i10 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i10);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i10}, null, null);
                return;
            } else if (i7 == 8) {
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                this.f3687h = true;
                return;
            } else {
                if (i7 != 10) {
                    return;
                }
                st.z0(1032, (bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280));
                return;
            }
        }
        if (b2 == 48) {
            if (f3680l == 0) {
                return;
            }
            int i11 = (bArr[i2 + 2] >> 7) & 1;
            if (u0.b.f17342o == 0) {
                if (i11 != 0) {
                    if (o1.u.T(a.b.O)) {
                        return;
                    }
                    st.t();
                    return;
                } else {
                    if (o1.u.T(a.b.O)) {
                        st.f();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (b2 == 49) {
            int i12 = pt.f9191a;
            if (i12 == 2818487 || i12 == 2884023 || i12 == 2949559 || i12 == 3015095) {
                return;
            }
            int i13 = ((bArr[i2 + 2] & 255) >> 7) & 1;
            if (i13 == 1) {
                st.a(1);
                return;
            } else {
                if (i13 == 0) {
                    st.a(0);
                    return;
                }
                return;
            }
        }
        switch (b2) {
            case 32:
                byte b5 = bArr[i2 + 2];
                byte b6 = bArr[i2 + 3];
                this.f3685f = b5 & 255;
                int i14 = 0;
                while (true) {
                    iArr = this.f3686g;
                    if (i14 < iArr.length) {
                        int i15 = this.f3685f;
                        if (i15 != iArr[i14][0]) {
                            i14++;
                        } else if (i15 != 0) {
                            this.f3684e = i14;
                        }
                    }
                }
                int i16 = this.f3685f;
                if (i16 != 3) {
                    if (i16 != 4) {
                        if (i16 == 33) {
                            for (int i17 = 0; i17 < (b6 & 255); i17++) {
                                l0.b0.l0(7, 0);
                            }
                            l0.b0.l0(7, 1);
                        } else if (i16 == 34) {
                            for (int i18 = 0; i18 < (b6 & 255); i18++) {
                                l0.b0.l0(8, 0);
                            }
                            l0.b0.l0(8, 1);
                        } else if (i16 == 36) {
                            for (int i19 = 0; i19 < (b6 & 255); i19++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                        } else if (i16 != 37) {
                            int i20 = b6 & 255;
                            if (i20 == 1) {
                                if (i14 < iArr.length) {
                                    l0.b0.l0(iArr[i14][1], 0);
                                }
                            } else if (i20 == 0) {
                                int i21 = this.f3684e;
                                if (i21 < iArr.length && i21 != 255) {
                                    l0.b0.l0(iArr[i21][1], 1);
                                }
                                this.f3684e = 255;
                            }
                        } else {
                            for (int i22 = 0; i22 < (b6 & 255); i22++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                        }
                    } else if ((b6 & 255) == 1) {
                        if (h0.c.E != 4) {
                            l0.b0.l0(4, 0);
                            l0.b0.l0(4, 1);
                        } else {
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                        }
                    }
                } else if ((b6 & 255) == 1) {
                    int i23 = h0.c.E;
                    if (i23 == 3 || i23 == 4 || i23 == 5) {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    } else {
                        l0.b0.l0(3, 0);
                        l0.b0.l0(3, 1);
                    }
                }
                break;
            case 33:
                st.z0(21, bArr[i2 + 3] & 255);
                int i24 = bArr[i2 + 2] & 255;
                st.z0(53, (i24 >> 5) & 1);
                st.z0(13, (i24 >> 4) & 1);
                st.z0(11, (i24 >> 3) & 1);
                st.z0(12, (i24 >> 2) & 1);
                st.z0(65, (i24 >> 1) & 1);
                st.z0(16, (i24 >> 0) & 1);
                int i25 = bArr[i2 + 4] & 255;
                if (i25 != 0) {
                    if (i25 == 1) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i25 == 2) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i25 == 3) {
                        i6 = 0;
                        i5 = 0;
                        i4 = 1;
                    } else if (i25 != 4) {
                        i4 = 0;
                        i6 = 0;
                    } else {
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                    }
                    i5 = i6;
                } else {
                    i4 = 0;
                    i5 = 0;
                    i6 = 1;
                }
                st.z0(18, i4);
                st.z0(19, i6);
                st.z0(20, i5);
                st.z0(27, bArr[i2 + 5] & 255);
                break;
            case 34:
                u0.d.R2(a3(bArr[i2 + 2] & 255));
                u0.d.S2(a3(bArr[i2 + 3] & 255));
                u0.d.T2(a3(bArr[i2 + 4] & 255));
                u0.d.U2(a3(bArr[i2 + 5] & 255));
                break;
            case 35:
                u0.d.D2(a3(bArr[i2 + 2] & 255));
                u0.d.E2(a3(bArr[i2 + 3] & 255));
                u0.d.F2(a3(bArr[i2 + 4] & 255));
                u0.d.G2(a3(bArr[i2 + 5] & 255));
                break;
            default:
                switch (b2) {
                    case 56:
                        st.z0(104, bArr[i2 + 2] & 255);
                        st.z0(105, bArr[i2 + 3] & 255);
                        st.z0(106, bArr[i2 + 4] & 255);
                        st.z0(107, bArr[i2 + 5] & 255);
                        st.z0(100, bArr[i2 + 6] & 255);
                        st.z0(101, bArr[i2 + 7] & 255);
                        st.z0(102, bArr[i2 + 8] & 255);
                        st.z0(103, bArr[i2 + 9] & 255);
                        break;
                    case 57:
                        st.z0(108, bArr[i2 + 2] & DhcpPacket.DHCP_DOMAIN_NAME);
                        st.z0(109, bArr[i2 + 3] & DhcpPacket.DHCP_DOMAIN_NAME);
                        st.z0(110, bArr[i2 + 4] & DhcpPacket.DHCP_DOMAIN_NAME);
                        st.z0(111, bArr[i2 + 5] & DhcpPacket.DHCP_DOMAIN_NAME);
                        break;
                    case 58:
                        byte b7 = bArr[i2 + 2];
                        if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                            st.z0(1, (b7 >> 4) & 1);
                            st.z0(2, (b7 >> 5) & 1);
                        } else {
                            st.z0(1, (b7 >> 5) & 1);
                            st.z0(2, (b7 >> 4) & 1);
                        }
                        st.z0(3, (b7 >> 3) & 1);
                        st.z0(4, (b7 >> 2) & 1);
                        st.z0(5, (b7 >> 1) & 1);
                        st.z0(0, (b7 >> 0) & 1);
                        st.z0(139, (bArr[i2 + 4] & 255) | ((bArr[i2 + 3] & 255) << 8));
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f3681b.j();
        u0.c.f17381m.d(l0.c0.f13064n);
        st.r0(this.f3690k);
        l0.b0.p0(l0.c0.f13065o);
        l0.b0.o0(this.f3689j);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 140) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            b3(iArr[0]);
            return;
        }
        if (i2 == 1) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, 131, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1029 && T2(iArr, 2)) {
            int iW = (iArr[1] * 800) / a.f.w();
            int i3 = (iArr[2] * 480) / a.f.i();
            z.k.s(227, 227, 5, (iW >> 8) & 255, iW & 255, (i3 >> 8) & 255, i3 & 255);
        }
    }

    public final int a3(int i2) {
        if (i2 == 0 || i2 == 1) {
            return 15;
        }
        if (i2 != 2) {
            return i2 != 3 ? 15 : 0;
        }
        return 5;
    }

    public final void b3(int i2) {
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 > 1) {
            i2 = 1;
        }
        f3680l = i2;
        st.z0(99, i2);
        int iB = this.f3681b.b(1, 0);
        int i3 = f3680l;
        if (iB != i3) {
            this.f3681b.g(1, i3);
        }
    }
}
