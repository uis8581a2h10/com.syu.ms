package k0;

import android.net.dhcp.DhcpPacket;
import android.os.Process;
import android.os.SystemProperties;
import android.provider.CalendarContract;

/* JADX INFO: loaded from: classes2.dex */
public class qo extends nt {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f9647j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9649c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f9650d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 2}, new int[]{6, 12}, new int[]{7, 76}, new int[]{8, 18}, new int[]{9, 26}, new int[]{10, 34}, new int[]{11, 35}, new int[]{12, 9}, new int[]{13, 29}, new int[]{14, 33}, new int[]{15, 32}, new int[]{16, 6}, new int[]{17, -1}, new int[]{18, -1}, new int[]{19, -1}, new int[]{20, -1}, new int[]{21, 24}, new int[]{22, 1}, new int[]{23, 54}, new int[]{24, 0}, new int[]{25, 13}, new int[]{26, 58}, new int[]{27, -1}, new int[]{28, 40}, new int[]{29, 41}, new int[]{30, 42}, new int[]{31, 43}, new int[]{32, 44}, new int[]{33, 45}, new int[]{34, 38}, new int[]{35, 32}, new int[]{36, 35}, new int[]{37, 34}, new int[]{38, 33}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9651e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f9652f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f9653g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9654h = 13;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o1.g0 f9655i = new o1.g0(getClass().getSimpleName(), 32);

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(qo.this.f9653g);
            qo.this.f9651e = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            qo qoVar = qo.this;
            int i2 = qoVar.f9651e - 1;
            qoVar.f9651e = i2;
            if (i2 <= 0) {
                l0.b0.p0(qoVar.f9653g);
                qo.this.f9651e = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                qo qoVar2 = qo.this;
                qoVar2.c3(qoVar2.f9655i.b(13, 0));
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f9655i.a();
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 1;
        otVar.f8833j = 0;
        otVar.f8837n = 0;
        otVar.f8838o = 1;
        otVar.f8835l = 1;
        u0.c.f17381m.a(this.f9652f, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 10) {
            st.j(bArr[i2 + 3], bArr[i2 + 4], (bArr[i2 + 2] & 1) != 1 ? 1 : 0, 480);
        }
        if (b2 == 53) {
            st.z0(98, bArr[i2 + 3] & 255);
            st.z0(99, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(100, ((bArr[i2 + 9] << 24) & 65280) | ((bArr[i2 + 10] << 16) & 65280) | ((bArr[i2 + 11] << 8) & 65280) | (bArr[i2 + 12] & 255));
            st.z0(1032, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            int i4 = i2 + 8;
            if ((bArr[i4] & 255) == 0) {
                u0.d.A3(0);
                return;
            } else {
                u0.d.A3(((bArr[i4] & 255) * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                return;
            }
        }
        if (b2 == 65) {
            int i5 = bArr[i2 + 2] & DhcpPacket.DHCP_DOMAIN_NAME;
            if (bArr[i2 + 3] == 1) {
                if (i5 != 0) {
                    st.a(1);
                } else {
                    st.a(0);
                }
                st.z0(Process.MEDIA_UID, i5);
                return;
            }
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (b2) {
            case 1:
                if (u0.b.f17352r0 == 0 && (bArr[i2 + 2] & 4) == 4 && !o1.u.S("com.syu.carui")) {
                    o1.u.z();
                    break;
                }
                break;
            case 2:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f9649c = b3 & 255;
                int i6 = 0;
                while (true) {
                    iArr = this.f9650d;
                    if (i6 < iArr.length) {
                        int i7 = this.f9649c;
                        if (i7 != iArr[i6][0]) {
                            i6++;
                        } else if (i7 != 0) {
                            this.f9648b = i6;
                        }
                    }
                }
                int i8 = this.f9649c;
                if (i8 != 27) {
                    switch (i8) {
                        case 17:
                            for (int i9 = 0; i9 < (b4 & 255); i9++) {
                                l0.b0.l0(7, 0);
                            }
                            l0.b0.l0(7, 1);
                            break;
                        case 18:
                            for (int i10 = 0; i10 < (b4 & 255); i10++) {
                                l0.b0.l0(8, 0);
                            }
                            l0.b0.l0(8, 1);
                            break;
                        case 19:
                            for (int i11 = 0; i11 < (b4 & 255); i11++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                            break;
                        case 20:
                            for (int i12 = 0; i12 < (b4 & 255); i12++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                            break;
                        default:
                            int i13 = b4 & 255;
                            if (i13 == 1) {
                                if (i6 < iArr.length) {
                                    l0.b0.l0(iArr[i6][1], 0);
                                }
                            } else if (i13 == 0) {
                                int i14 = this.f9648b;
                                if (i14 < iArr.length && i14 != 255) {
                                    l0.b0.l0(iArr[i14][1], 1);
                                }
                                this.f9648b = 255;
                            }
                            break;
                    }
                } else if ((b4 & 255) == 1 && !o1.u.S("com.syu.carui")) {
                    o1.u.z();
                    break;
                }
                break;
            case 3:
                int i15 = i2 + 2;
                st.z0(10, (bArr[i15] >> 7) & 1);
                st.z0(11, (bArr[i15] >> 6) & 1);
                st.z0(12, (bArr[i15] >> 5) & 1);
                st.z0(13, (bArr[i15] >> 4) & 1);
                st.z0(26, (bArr[i15] >> 3) & 1);
                st.z0(62, (bArr[i15] >> 2) & 1);
                st.z0(15, (bArr[i15] >> 0) & 1);
                st.z0(16, (bArr[i15] >> 0) & 1);
                int i16 = i2 + 3;
                st.z0(18, (bArr[i16] >> 7) & 1);
                st.z0(19, (bArr[i16] >> 6) & 1);
                st.z0(20, (bArr[i16] >> 5) & 1);
                st.z0(49, (bArr[i16] >> 4) & 1);
                st.z0(21, (bArr[i16] >> 0) & 15);
                int i17 = i2 + 4;
                int i18 = bArr[i17] & 255;
                int i19 = i2 + 5;
                int i20 = bArr[i19] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i18 = bArr[i19] & 255;
                    i20 = bArr[i17] & 255;
                }
                if (i18 == 0) {
                    st.z0(27, -2);
                } else if (i18 == 127) {
                    st.z0(27, -1);
                } else if (i18 != 255) {
                    st.z0(27, i18);
                } else {
                    st.z0(27, -3);
                }
                if (i20 == 0) {
                    st.z0(28, -2);
                } else if (i20 == 127) {
                    st.z0(28, -1);
                } else if (i20 != 255) {
                    st.z0(28, i20);
                } else {
                    st.z0(28, -3);
                }
                int i21 = i2 + 6;
                st.z0(53, (bArr[i21] >> 3) & 1);
                st.z0(31, (bArr[i21] >> 2) & 1);
                st.z0(32, (bArr[i21] >> 1) & 1);
                st.z0(37, (bArr[i21] >> 0) & 1);
                int i22 = i2 + 7;
                st.z0(29, (bArr[i22] >> 4) & 15);
                st.z0(30, (bArr[i22] >> 0) & 15);
                int i23 = i2 + 8;
                st.z0(22, (bArr[i23] >> 7) & 1);
                st.z0(23, (bArr[i23] >> 6) & 1);
                st.z0(24, (bArr[i23] >> 5) & 1);
                st.z0(50, (bArr[i23] >> 4) & 1);
                st.z0(25, (bArr[i23] >> 0) & 15);
                break;
            case 4:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
                break;
            case 5:
                int i24 = i2 + 2;
                int i25 = bArr[i24] & 255;
                int i26 = i2 + 3;
                int i27 = bArr[i26] & 255;
                int i28 = i2 + 4;
                int i29 = bArr[i28] & 255;
                int i30 = i2 + 5;
                int i31 = bArr[i30] & 255;
                if (i25 == 0 && i27 == 0 && i29 == 0 && i31 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i25 || l0.c0.f13058h != i27 || l0.c0.f13059i != i29 || l0.c0.f13060j != i31) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i25;
                l0.c0.f13058h = i27;
                l0.c0.f13059i = i29;
                l0.c0.f13060j = i31;
                u0.d.D2(l0.c0.E0(bArr[i24] & 255));
                u0.d.E2(l0.c0.E0(bArr[i26] & 255));
                u0.d.F2(l0.c0.E0(bArr[i28] & 255));
                u0.d.G2(l0.c0.E0(bArr[i30] & 255));
                break;
            case 6:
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
                st.z0(0, (i32 >> 2) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f9655i.j();
        u0.c.f17381m.d(this.f9652f);
        l0.b0.p0(this.f9653g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 102) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 130, 3, iArr[0], iArr[1], iArr[2]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 255, 1, iArr[0]);
            return;
        }
        if (i2 == 2) {
            z.k.s(227, 167, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
            return;
        }
        if (i2 == 3) {
            z.k.s(227, 168, 2, iArr[0], iArr[1]);
        } else if (i2 == 4 && (iArr[0] & 255) == 250) {
            c3(iArr[1]);
        }
    }

    public final void c3(int i2) {
        st.z0(101, i2);
        f9647j = i2;
        int iB = this.f9655i.b(13, 0);
        int i3 = f9647j;
        if (iB != i3) {
            this.f9655i.g(13, i3);
        }
    }
}
