package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.util.DisplayMetrics;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class us extends nt {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f11200l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11202c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11203d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{19, 34}, new int[]{20, 35}, new int[]{21, 6}, new int[]{22, 29}, new int[]{23, 5}, new int[]{129, 7}, new int[]{130, 8}, new int[]{131, 31}, new int[]{132, 30}, new int[]{133, 31}, new int[]{134, 30}, new int[]{135, 0}, new int[]{136, 2}, new int[]{177, 54}, new int[]{178, 54}, new int[]{179, 74}, new int[]{180, 75}, new int[]{181, 16}, new int[]{182, 12}, new int[]{183, 27}, new int[]{184, 28}, new int[]{185, 22}, new int[]{186, 24}, new int[]{187, 9}, new int[]{188, 1}, new int[]{208, 62}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11204e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11205f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f11206g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11207h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f11208i = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11209j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f11210k = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = us.f11200l;
            int i3 = pt.Q;
            if (i2 != i3) {
                us.f11200l = i3;
                if (u0.b.f17352r0 == 0) {
                    int i4 = us.f11200l;
                    if (i4 == 1) {
                        if (o1.u.a0()) {
                            return;
                        }
                        SystemProperties.set("persist.lesc.video.ignore", "true");
                        a.i.a0(200L);
                        o1.u.z();
                        float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                        us.this.f11205f = y0.f.f18032c;
                        y0.h.t0((int) f2);
                        us.this.f11204e = true;
                        return;
                    }
                    if (i4 == 0) {
                        if (us.this.f11204e && o1.u.a0()) {
                            o1.u.k();
                            a.i.a0(350L);
                            SystemProperties.set("persist.lesc.video.ignore", "false");
                            y0.h.t0(us.this.f11205f);
                            a.f.p().t(LogType.CANBUS, "Out iJumppage = " + us.this.f11204e + " ----JumpPage.isCarUiTop() = " + o1.u.a0());
                        }
                        us.this.f11204e = false;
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
            l0.b0.b(us.this.f11210k);
            us.this.f11207h = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            us usVar = us.this;
            int i2 = usVar.f11207h - 1;
            usVar.f11207h = i2;
            if (i2 <= 0) {
                l0.b0.p0(usVar.f11210k);
                us.this.f11207h = 6;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                z.k.s(227, 144, 2, 48, 0);
                int i3 = pt.f9191a;
                if (i3 == 13435336) {
                    z.k.s(227, 226, 1, 0);
                } else {
                    if (i3 != 13500872) {
                        return;
                    }
                    z.k.s(227, 226, 1, 1);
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
        u0.c.f17381m.a(this.f11208i, 1);
        qt.f9703d.a(this.f11206g, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 1;
        otVar.f8835l = 1;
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
        int i4;
        byte b2;
        int i5;
        int i6;
        byte b3 = bArr[i2];
        if (b3 == 29) {
            int i7 = i2 + 2;
            int i8 = bArr[i7] & 255;
            int i9 = i2 + 3;
            int i10 = bArr[i9] & 255;
            int i11 = i2 + 4;
            int i12 = bArr[i11] & 255;
            int i13 = i2 + 5;
            int i14 = 255 & bArr[i13];
            if (u0.b.f17342o == 0) {
                if (l0.c0.f13057g != i8 || l0.c0.f13058h != i10 || l0.c0.f13059i != i12 || l0.c0.f13060j != i14) {
                    if (i8 != 0 || i10 != 0 || i12 != 0 || i14 != 0 || l0.c0.f13053c != 0 || l0.c0.f13054d != 0 || l0.c0.f13055e != 0 || l0.c0.f13056f != 0) {
                        u0.d.C2(1);
                    } else if (u0.b.f17345p == 1) {
                        l0.c0.f13061k = 2;
                        l0.b0.b(l0.c0.f13062l);
                    }
                }
                l0.c0.f13057g = i8;
                l0.c0.f13058h = i10;
                l0.c0.f13059i = i12;
                l0.c0.f13060j = i14;
            }
            u0.d.D2(l0.c0.E0(bArr[i7]));
            u0.d.E2(l0.c0.E0(bArr[i9]));
            u0.d.F2(l0.c0.E0(bArr[i11]));
            u0.d.G2(l0.c0.E0(bArr[i13]));
            return;
        }
        if (b3 == 30) {
            int i15 = i2 + 2;
            int i16 = bArr[i15] & 255;
            int i17 = i2 + 3;
            int i18 = bArr[i17] & 255;
            int i19 = i2 + 4;
            int i20 = bArr[i19] & 255;
            int i21 = i2 + 5;
            int i22 = 255 & bArr[i21];
            if (u0.b.f17342o == 0) {
                if (l0.c0.f13053c != i16 || l0.c0.f13054d != i18 || l0.c0.f13055e != i20 || l0.c0.f13056f != i22) {
                    if (i16 != 0 || i18 != 0 || i20 != 0 || i22 != 0 || l0.c0.f13057g != 0 || l0.c0.f13058h != 0 || l0.c0.f13059i != 0 || l0.c0.f13060j != 0) {
                        u0.d.C2(1);
                    } else if (u0.b.f17345p == 1) {
                        l0.c0.f13061k = 2;
                        l0.b0.b(l0.c0.f13062l);
                    }
                }
                l0.c0.f13053c = i16;
                l0.c0.f13054d = i18;
                l0.c0.f13055e = i20;
                l0.c0.f13056f = i22;
            }
            u0.d.R2(l0.c0.E0(bArr[i15]));
            u0.d.S2(l0.c0.E0(bArr[i17]));
            u0.d.T2(l0.c0.E0(bArr[i19]));
            u0.d.U2(l0.c0.E0(bArr[i21]));
            return;
        }
        if (b3 == 32) {
            byte b4 = bArr[i2 + 2];
            byte b5 = bArr[i2 + 3];
            this.f11202c = b4 & 255;
            int i23 = 0;
            while (true) {
                iArr = this.f11203d;
                if (i23 >= iArr.length) {
                    break;
                }
                int i24 = this.f11202c;
                if (i24 == iArr[i23][0]) {
                    if (i24 == 0) {
                        break;
                    }
                    this.f11201b = i23;
                    break;
                }
                i23++;
            }
            switch (this.f11202c) {
                case 129:
                    for (int i25 = 0; i25 < (b5 & 255); i25++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                    break;
                case 130:
                    for (int i26 = 0; i26 < (b5 & 255); i26++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    break;
                case 131:
                case 133:
                    for (int i27 = 0; i27 < (b5 & 255); i27++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                    break;
                case 132:
                case 134:
                    for (int i28 = 0; i28 < (b5 & 255); i28++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                    break;
                default:
                    int i29 = b5 & 255;
                    if (i29 != 0) {
                        if (i23 < iArr.length) {
                            l0.b0.l0(iArr[i23][1], 0);
                        }
                    } else if (i29 == 0) {
                        int i30 = this.f11201b;
                        if (i30 < iArr.length) {
                            i4 = 255;
                            if (i30 != 255) {
                                l0.b0.l0(iArr[i30][1], 1);
                            }
                        } else {
                            i4 = 255;
                        }
                        this.f11201b = i4;
                    }
                    break;
            }
            return;
        }
        if (b3 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b3 == 104) {
            int i31 = i2 + 2;
            st.z0(107, (bArr[i31] >> 0) & 1);
            st.z0(108, (bArr[i31] >> 1) & 1);
            st.z0(109, (bArr[i31] >> 2) & 1);
            st.z0(110, (bArr[i31] >> 3) & 1);
            st.z0(111, (bArr[i31] >> 4) & 1);
            st.z0(112, (bArr[i31] >> 5) & 1);
            return;
        }
        if (b3 == 36) {
            int i32 = bArr[i2 + 2] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (i32 >> 6) & 1);
                st.z0(1, (i32 >> 7) & 1);
            } else {
                st.z0(2, (i32 >> 7) & 1);
                st.z0(1, (i32 >> 6) & 1);
            }
            st.z0(4, (i32 >> 5) & 1);
            st.z0(3, (i32 >> 4) & 1);
            st.z0(5, (i32 >> 3) & 1);
            return;
        }
        if (b3 == 37) {
            byte b6 = bArr[i2 + 2];
            int[] iArr2 = new int[1];
            iArr2[0] = (b6 & 128) == 0 ? 0 : 1;
            st.z0(98, iArr2);
            int[] iArr3 = new int[1];
            iArr3[0] = (b6 & 64) == 0 ? 0 : 1;
            st.z0(99, iArr3);
            int[] iArr4 = new int[1];
            iArr4[0] = (b6 & 32) == 0 ? 0 : 1;
            st.z0(100, iArr4);
            int[] iArr5 = new int[1];
            iArr5[0] = (b6 & 4) == 0 ? 0 : 1;
            st.z0(101, iArr5);
            int i33 = (b6 & 3) << 24;
            int i34 = bArr[i2 + 3] & 255;
            if (i34 == 255) {
                i34 = 16777215;
            }
            st.z0(102, i34 | i33);
            int i35 = bArr[i2 + 4] & 255;
            if (i35 == 255) {
                i35 = 16777215;
            }
            st.z0(103, i35 | i33);
            int i36 = bArr[i2 + 5] & 255;
            if (i36 == 255) {
                i36 = 16777215;
            }
            st.z0(104, i36 | i33);
            int i37 = bArr[i2 + 6] & 255;
            if (i37 == 255) {
                i37 = 16777215;
            }
            st.z0(105, i37 | i33);
            int i38 = bArr[i2 + 7] & 255;
            st.z0(106, i33 | (i38 != 255 ? i38 : 16777215));
            return;
        }
        if (b3 != 40) {
            if (b3 != 41) {
                return;
            }
            st.k(bArr[i2 + 2], bArr[i2 + 3], false, 380);
            return;
        }
        int i39 = bArr[i2 + 2] & 255;
        int i40 = bArr[i2 + 3] & 255;
        int i41 = i2 + 4;
        int i42 = bArr[i41] & 255;
        int i43 = i2 + 5;
        int i44 = bArr[i43] & 255;
        int i45 = bArr[i2 + 6] & 255;
        st.z0(10, (i39 >> 7) & 1);
        st.z0(11, (i39 >> 6) & 1);
        st.z0(12, (i39 >> 5) & 1);
        st.z0(34, (i39 >> 4) & 1);
        st.z0(13, (i39 >> 3) & 1);
        st.z0(14, (i39 >> 2) & 1);
        st.z0(15, (i39 >> 1) & 1);
        st.z0(17, (i39 >> 0) & 1);
        st.z0(37, i45 & 1);
        if (pt.f9191a == 13435336) {
            st.z0(18, (i40 >> 7) & 1);
            st.z0(19, (i40 >> 6) & 1);
            st.z0(20, (i40 >> 5) & 1);
        }
        st.z0(21, i40 & 15);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i42 = bArr[i43] & 255;
            i44 = bArr[i41] & 255;
        }
        if (i42 == 0) {
            st.z0(27, -2);
        } else if (i42 == 31) {
            st.z0(27, -3);
        } else if (pt.f9203g[37] == 1) {
            if (i42 >= 1 && i42 <= 29) {
                st.z0(27, (i42 * 10) + DisplayMetrics.DENSITY_XXXHIGH);
            } else if (i42 < 33 || i42 > 38) {
                st.z0(27, -1);
            } else {
                st.z0(27, ((i42 - 33) * 10) + 590);
            }
        } else if (i42 >= 1 && i42 <= 29) {
            st.z0(27, (i42 + 35) * 5);
        } else if (i42 < 33 || i42 > 38) {
            st.z0(27, -1);
        } else {
            st.z0(27, ((i42 - 33) * 5) + 150);
        }
        if (i44 == 0) {
            st.z0(28, -2);
        } else if (i44 == 31) {
            st.z0(28, -3);
        } else if (pt.f9203g[37] == 1) {
            if (i44 >= 1 && i44 <= 29) {
                st.z0(28, (i44 * 10) + DisplayMetrics.DENSITY_XXXHIGH);
            } else if (i44 < 33 || i44 > 38) {
                st.z0(28, -1);
            } else {
                st.z0(28, ((i44 - 33) * 10) + 590);
            }
        } else if (i44 >= 1 && i44 <= 29) {
            st.z0(28, (i44 + 35) * 5);
        } else if (i44 < 33 || i44 > 38) {
            st.z0(28, -1);
        } else {
            st.z0(28, ((i44 - 33) * 5) + 150);
        }
        st.z0(33, (i45 >> 7) & 1);
        st.z0(16, (i45 >> 6) & 1);
        st.z0(35, (i45 >> 5) & 1);
        st.z0(54, (i45 >> 4) & 1);
        st.z0(53, (i45 >> 3) & 1);
        st.z0(67, (i45 >> 2) & 1);
        st.z0(86, (i45 >> 1) & 1);
        int i46 = bArr[i2 + 7] & 255;
        if (i46 == 255) {
            u0.d.A3(0);
        } else if (pt.f9203g[37] == 1) {
            u0.d.B3((((i46 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR) | 268435456) & (-1));
        } else {
            u0.d.A3((i46 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
        }
        byte b7 = bArr[i2 + 8];
        if (b7 == 0) {
            st.z0(40, -2);
        } else if (b7 == 31) {
            st.z0(40, -3);
        } else if (pt.f9203g[37] == 1) {
            if (b7 >= 1 && b7 <= 29) {
                st.z0(40, (b7 * 10) + DisplayMetrics.DENSITY_XXXHIGH);
            } else if (b7 < 33 || b7 > 38) {
                st.z0(40, -1);
            } else {
                st.z0(40, ((b7 - 33) * 10) + 590);
            }
        } else if (b7 >= 1 && b7 <= 29) {
            st.z0(40, (b7 + 35) * 5);
        } else if (b7 < 33 || b7 > 38) {
            st.z0(40, -1);
        } else {
            st.z0(40, ((b7 - 33) * 5) + 150);
        }
        byte b8 = bArr[i2 + 10];
        if (b8 == 0) {
            st.z0(41, -2);
        } else if (b8 == 31) {
            st.z0(41, -3);
        } else if (pt.f9203g[37] == 1) {
            if (b8 >= 1 && b8 <= 29) {
                st.z0(41, (b8 * 10) + DisplayMetrics.DENSITY_XXXHIGH);
            } else if (b8 < 33 || b8 > 38) {
                st.z0(41, -1);
            } else {
                st.z0(41, ((b8 - 33) * 10) + 590);
            }
        } else if (b8 >= 1 && b8 <= 29) {
            st.z0(41, (b8 + 35) * 5);
        } else if (b8 < 33 || b8 > 38) {
            st.z0(41, -1);
        } else {
            st.z0(41, ((b8 - 33) * 5) + 150);
        }
        byte b9 = bArr[i2 + 9];
        st.z0(42, (b9 >> 7) & 1);
        st.z0(46, (b9 >> 6) & 1);
        st.z0(47, (b9 >> 5) & 1);
        st.z0(43, (b9 >> 4) & 1);
        st.z0(44, b9 & DhcpPacket.DHCP_DOMAIN_NAME);
        int i47 = i2 + 11;
        st.z0(80, (bArr[i47] >> 6) & 1);
        if (pt.f9191a == 13500872) {
            int i48 = ((bArr[i47] >> 4) & 1) == 1 ? 1 : 0;
            int i49 = i48;
            int i50 = i49;
            int i51 = bArr[i47] & 3;
            if (i51 != 1) {
                b2 = 2;
                if (i51 != 2) {
                    if (i51 == 3) {
                        i50 = 1;
                    }
                    i5 = 0;
                } else {
                    i50 = 1;
                    i5 = 1;
                }
            } else {
                b2 = 2;
                i5 = 1;
            }
            int i52 = (bArr[i47] >> b2) & 3;
            if (i52 == 1) {
                i6 = 1;
            } else if (i52 != b2) {
                if (i52 == 3) {
                    i48 = 1;
                }
                i6 = 0;
            } else {
                i6 = 1;
                i48 = 1;
            }
            st.z0(18, i50);
            st.z0(19, i5);
            st.z0(20, i50);
            st.z0(22, i49);
            st.z0(23, i6);
            st.z0(24, i48);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f11208i);
        l0.b0.p0(this.f11210k);
        qt.f9703d.d(this.f11206g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 113) {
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
            z.k.s(227, 141, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 2) {
            z.k.s(227, 134, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 3) {
            z.k.s(227, 227, 1, iArr[0]);
        } else if (i2 == 4) {
            z.k.s(227, 224, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 5) {
                return;
            }
            z.k.s(227, 230, 2, iArr[0], iArr[1]);
        }
    }
}
