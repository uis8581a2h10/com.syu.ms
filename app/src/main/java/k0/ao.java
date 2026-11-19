package k0;

import android.content.Intent;
import android.os.SystemProperties;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class ao extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3408b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3411e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3409c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f3410d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 13}, new int[]{6, 6}, new int[]{7, 29}, new int[]{8, 34}, new int[]{9, 35}, new int[]{10, 12}, new int[]{12, 2}, new int[]{17, 18}, new int[]{18, 26}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3412f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f3413g = {new int[]{6, 3}, new int[]{7, 4}, new int[]{8, 29}, new int[]{9, 6}, new int[]{11, 38}, new int[]{12, 1}, new int[]{14, 30}, new int[]{15, 31}, new int[]{16, 32}, new int[]{17, 33}, new int[]{18, 34}, new int[]{19, 35}, new int[]{32, 54}, new int[]{49, 40}, new int[]{50, 41}, new int[]{51, 42}, new int[]{52, 43}, new int[]{53, 44}, new int[]{54, 45}, new int[]{63, 13}, new int[]{65, 25}, new int[]{66, 72}, new int[]{67, 71}, new int[]{77, 5}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3414h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3415i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f3416j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f3417k = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(ao.this.f3417k);
            ao.this.f3415i = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ao aoVar = ao.this;
            int i2 = aoVar.f3415i - 1;
            aoVar.f3415i = i2;
            if (i2 <= 0) {
                l0.b0.p0(aoVar.f3417k);
                ao.this.f3415i = 5;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                switch (pt.f9191a) {
                    case 8520132:
                        z.k.s(227, 226, 1, 1);
                        break;
                    case 8585668:
                        z.k.s(227, 226, 1, 4);
                        break;
                    case 14418372:
                        z.k.s(227, 226, 1, 2);
                        break;
                    case 14483908:
                        z.k.s(227, 226, 1, 3);
                        break;
                    case 14549444:
                        z.k.s(227, 226, 1, 5);
                        break;
                    case 14614980:
                        z.k.s(227, 226, 1, 6);
                        break;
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
        u0.c.f17381m.a(this.f3416j, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int[][] iArr2;
        int i5;
        byte b2 = bArr[i2];
        if (b2 == 16) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f3412f = b3 & 255;
            int i6 = 0;
            while (true) {
                iArr = this.f3413g;
                if (i6 >= iArr.length) {
                    break;
                }
                int i7 = this.f3412f;
                if (i7 == iArr[i6][0]) {
                    if (i7 == 0) {
                        break;
                    }
                    this.f3411e = i6;
                    break;
                }
                i6++;
            }
            int i8 = this.f3412f;
            if (i8 == 14) {
                for (int i9 = 0; i9 < (b4 & 255); i9++) {
                    l0.b0.l0(8, 0);
                    l0.b0.l0(8, 1);
                }
                return;
            }
            if (i8 == 15) {
                for (int i10 = 0; i10 < (b4 & 255); i10++) {
                    l0.b0.l0(7, 0);
                    l0.b0.l0(7, 1);
                }
                return;
            }
            int i11 = b4 & 255;
            if (i11 == 1) {
                if (i6 < iArr.length) {
                    l0.b0.l0(iArr[i6][1], 0);
                    return;
                }
                return;
            } else {
                if (i11 == 0) {
                    int i12 = this.f3411e;
                    if (i12 < iArr.length) {
                        i4 = 255;
                        if (i12 != 255) {
                            l0.b0.l0(iArr[i12][1], 1);
                        }
                    } else {
                        i4 = 255;
                    }
                    this.f3411e = i4;
                    return;
                }
                return;
            }
        }
        if (b2 == 41) {
            st.m(bArr[i2 + 2], 0, 128, true, 128);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 114) {
            switch (bArr[i2 + 2]) {
                case 1:
                    int i13 = i2 + 3;
                    st.z0(98, (bArr[i13] >> 7) & 1);
                    st.z0(99, bArr[i13] & 127);
                    break;
                case 2:
                    st.z0(100, bArr[i2 + 3] & 255);
                    break;
                case 3:
                    st.z0(101, bArr[i2 + 3] & 255);
                    break;
                case 4:
                    st.z0(102, bArr[i2 + 3] & 255);
                    break;
                case 5:
                    st.z0(103, bArr[i2 + 3] & 255);
                    break;
                case 6:
                    st.z0(104, bArr[i2 + 3] & 255);
                    break;
                case 7:
                    st.z0(105, bArr[i2 + 3] & 255);
                    break;
            }
        }
        if (b2 == 115) {
            int i14 = i2 + 2;
            st.z0(106, (bArr[i14] >> 4) & 15);
            st.z0(107, (bArr[i14] >> 0) & 15);
            int i15 = i2 + 3;
            st.z0(108, (bArr[i15] >> 4) & 15);
            st.z0(109, (bArr[i15] >> 0) & 15);
            int i16 = i2 + 4;
            st.z0(110, 15 & (bArr[i16] >> 4));
            st.z0(111, (bArr[i16] >> 3) & 1);
            int i17 = i2 + 5;
            st.z0(112, (bArr[i17] >> 7) & 1);
            st.z0(112, (bArr[i17] >> 0) & 127);
            return;
        }
        if (b2 == 120) {
            int i18 = i2 + 2;
            st.z0(114, (bArr[i18] >> 0) & 1);
            st.z0(115, (bArr[i18] >> 1) & 1);
            st.z0(116, (bArr[i18] >> 2) & 1);
            st.z0(117, (bArr[i18] >> 3) & 1);
            st.z0(118, (bArr[i18] >> 4) & 1);
            st.z0(119, (bArr[i18] >> 5) & 1);
            int i19 = i2 + 3;
            st.z0(120, (bArr[i19] >> 4) & 15);
            st.z0(121, (bArr[i19] >> 0) & 15);
            return;
        }
        if (b2 == 121) {
            int i20 = i2 + 2;
            st.z0(122, bArr[i20] & 255);
            if (bArr[i20] != this.f3414h) {
                byte b5 = bArr[i20];
                this.f3414h = b5;
                if (b5 == 1) {
                    b3();
                } else if (b5 == 2) {
                    a3();
                } else if (b5 == 4) {
                    c3();
                }
            } else if (bArr[i20] == 2 && u0.b.D != 11) {
                a3();
            } else if (bArr[i20] == 1 && u0.b.D != 11) {
                b3();
            } else if (bArr[i20] == 4 && u0.b.D != 11) {
                c3();
            }
            int i21 = bArr[i20] & 255;
            if (i21 == 1) {
                int i22 = i2 + 3;
                if (bArr[i22] == 0) {
                    st.z0(123, bArr[i2 + 4] & 255);
                    int i23 = i2 + 5;
                    st.z0(124, (bArr[i23] >> 7) & 1);
                    st.z0(125, (bArr[i23] >> 5) & 1);
                    st.z0(126, (bArr[i23] >> 0) & 15);
                    st.z0(127, (bArr[i2 + 7] & 255) | (65280 & (bArr[i2 + 6] << 8)));
                    return;
                }
                if (bArr[i22] == 1) {
                    st.z0(123, bArr[i2 + 4] & 255);
                    st.z0(128, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 6] & 255));
                    st.z0(129, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
                    st.z0(130, ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 10] & 255));
                    st.z0(131, ((bArr[i2 + 11] << 8) & 65280) | (bArr[i2 + 12] & 255));
                    st.z0(132, ((bArr[i2 + 13] << 8) & 65280) | (bArr[i2 + 14] & 255));
                    st.z0(133, (bArr[i2 + 16] & 255) | (65280 & (bArr[i2 + 15] << 8)));
                    return;
                }
                return;
            }
            if (i21 == 2 || i21 == 4) {
                int i24 = i2 + 3;
                if (bArr[i24] == 0) {
                    st.z0(134, bArr[i2 + 4] & 255);
                    st.z0(135, bArr[i2 + 5] & 255);
                    st.z0(136, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                    st.z0(137, (65280 & (bArr[i2 + 8] << 8)) | (bArr[i2 + 9] & 255));
                    st.z0(140, bArr[i2 + 10] & 255);
                    st.z0(139, bArr[i2 + 11] & 255);
                    st.z0(138, bArr[i2 + 12] & 255);
                    return;
                }
                if (bArr[i24] == 1) {
                    int i25 = i2 + 4;
                    st.z0(141, (bArr[i25] >> 5) & 7);
                    st.z0(142, (bArr[i25] >> 4) & 1);
                    st.z0(143, (bArr[i25] >> 3) & 1);
                    st.z0(146, bArr[i2 + 5] & 255);
                    st.z0(145, bArr[i2 + 6] & 255);
                    st.z0(144, bArr[i2 + 7] & 255);
                    return;
                }
                return;
            }
            return;
        }
        switch (b2) {
            case 32:
                byte b6 = bArr[i2 + 2];
                byte b7 = bArr[i2 + 3];
                this.f3409c = b6 & 255;
                int i26 = 0;
                while (true) {
                    iArr2 = this.f3410d;
                    if (i26 < iArr2.length) {
                        int i27 = this.f3409c;
                        if (i27 != iArr2[i26][0]) {
                            i26++;
                        } else if (i27 != 0) {
                            this.f3408b = i26;
                        }
                    }
                }
                if (this.f3409c != 16) {
                    int i28 = b7 & 255;
                    if (i28 == 1) {
                        if (i26 < iArr2.length) {
                            l0.b0.l0(iArr2[i26][1], 0);
                        }
                    } else if (i28 == 0) {
                        int i29 = this.f3408b;
                        if (i29 < iArr2.length) {
                            i5 = 255;
                            if (i29 != 255) {
                                l0.b0.l0(iArr2[i29][1], 1);
                            }
                        } else {
                            i5 = 255;
                        }
                        this.f3408b = i5;
                    }
                } else if ((b7 & 255) == 1) {
                    int i30 = h0.c.E;
                    if (i30 == 3 || i30 == 5) {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    } else {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                    }
                }
                break;
            case 33:
                int i31 = bArr[i2 + 2] & 255;
                int i32 = bArr[i2 + 3] & 255;
                int i33 = i2 + 4;
                int i34 = bArr[i33] & 255;
                int i35 = i2 + 5;
                int i36 = bArr[i35] & 255;
                int i37 = bArr[i2 + 6] & 255;
                int i38 = bArr[i2 + 7] & 255;
                st.z0(10, (i31 >> 7) & 1);
                st.z0(11, (i31 >> 6) & 1);
                st.z0(12, (i31 >> 4) & 3);
                st.z0(13, (i31 >> 3) & 1);
                st.z0(14, (i31 >> 2) & 1);
                st.z0(65, (i31 >> 1) & 1);
                st.z0(16, (i31 >> 0) & 1);
                st.z0(18, (i32 >> 7) & 1);
                st.z0(19, (i32 >> 6) & 1);
                st.z0(20, (i32 >> 5) & 1);
                st.z0(21, i32 & 15);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i34 = bArr[i35] & 255;
                    i36 = bArr[i33] & 255;
                }
                int i39 = i34 & 255;
                int i40 = i36 & 255;
                if (i39 == 0) {
                    st.z0(27, -2);
                } else if (i39 == 127) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, i39);
                }
                if (i40 == 0) {
                    st.z0(28, -2);
                } else if (i40 == 127) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, i40);
                }
                st.z0(76, (i37 >> 3) & 1);
                if (i38 == 128) {
                    u0.d.A3(0);
                } else if ((i38 & 128) != 0) {
                    u0.d.A3(1000 - ((256 - i38) * 10));
                } else {
                    u0.d.A3((i38 * 10) + 1000);
                }
                break;
            case 34:
                int i41 = i2 + 2;
                u0.d.R2(l0.c0.K0((bArr[i41] >> 4) & 15));
                u0.d.S2(l0.c0.K0((bArr[i41] >> 0) & 15));
                int i42 = i2 + 3;
                u0.d.T2(l0.c0.K0((bArr[i42] >> 4) & 15));
                u0.d.U2(l0.c0.K0((bArr[i42] >> 0) & 15));
                break;
            case 35:
                int i43 = i2 + 2;
                int i44 = (bArr[i43] >> 4) & 15;
                int i45 = (bArr[i43] >> 0) & 15;
                int i46 = i2 + 3;
                int i47 = (bArr[i46] >> 4) & 15;
                int i48 = (bArr[i46] >> 0) & 15;
                if (i44 == 0 && i45 == 0 && i47 == 0 && i48 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i44 || l0.c0.f13058h != i45 || l0.c0.f13059i != i47 || l0.c0.f13060j != i48) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i44;
                l0.c0.f13058h = i45;
                l0.c0.f13059i = i47;
                l0.c0.f13060j = i48;
                u0.d.D2(l0.c0.K0((bArr[i43] >> 4) & 15));
                u0.d.E2(l0.c0.K0((bArr[i43] >> 0) & 15));
                u0.d.F2(l0.c0.K0((bArr[i46] >> 4) & 15));
                u0.d.G2(l0.c0.K0((bArr[i46] >> 0) & 15));
                break;
            case 36:
                int i49 = bArr[i2 + 2] & 255;
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (i49 >> 6) & 1);
                    st.z0(1, (i49 >> 7) & 1);
                } else {
                    st.z0(2, (i49 >> 7) & 1);
                    st.z0(1, (i49 >> 6) & 1);
                }
                st.z0(4, (i49 >> 5) & 1);
                st.z0(3, (i49 >> 4) & 1);
                st.z0(5, (i49 >> 3) & 1);
                st.z0(0, (i49 >> 2) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f3416j);
        l0.b0.p0(this.f3417k);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 147) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 130, 2, iArr[0], iArr[1]);
        } else if (i2 == 1) {
            z.k.s(227, 131, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 2) {
                return;
            }
            z.k.s(227, 144, 1, iArr[0]);
        }
    }

    public final void a3() {
        try {
            if (st.j0().equals("com.syu.carinfo.xc.lexus.XCLexusCd")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.xc.lexus.XCLexusCd");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b3() {
        try {
            if (st.j0().equals("com.syu.carinfo.xc.lexus.XCLexusRadio")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.xc.lexus.XCLexusRadio");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c3() {
        try {
            if (st.j0().equals("com.syu.carinfo.xc.lexus.XCLexusCarUSB")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.xc.lexus.XCLexusCarUSB");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
