package k0;

import android.drm.DrmManagerClient;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class zk extends nt {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Runnable f12926n = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12927b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12930e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12928c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12929d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{8, 3}, new int[]{9, 4}, new int[]{12, 2}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12931f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f12932g = {new int[]{1, 0}, new int[]{2, 3}, new int[]{3, 4}, new int[]{5, 38}, new int[]{6, 6}, new int[]{9, 12}, new int[]{17, 11}, new int[]{20, 1}, new int[]{22, 29}, new int[]{23, 34}, new int[]{24, 35}, new int[]{25, 32}, new int[]{26, 33}, new int[]{32, 1}, new int[]{36, 54}, new int[]{40, 18}, new int[]{51, 24}, new int[]{55, 55}, new int[]{62, 13}, new int[]{69, 7}, new int[]{70, 8}, new int[]{87, 31}, new int[]{88, 30}, new int[]{112, 49}, new int[]{113, 40}, new int[]{114, 41}, new int[]{115, 42}, new int[]{116, 43}, new int[]{117, 44}, new int[]{118, 45}, new int[]{119, 46}, new int[]{120, 47}, new int[]{121, 48}, new int[]{122, 50}, new int[]{123, 51}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f12933h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12934i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f12935j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12936k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f12937l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f12938m = new d();

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            zk.a3();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / 10000;
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (zk.this.f12933h == millis && zk.this.f12934i == zIs24HourFormat) {
                return;
            }
            zk.this.f12933h = millis;
            zk.this.f12934i = zIs24HourFormat ? 1 : 0;
            z.k.s(227, 10, -53, 0, (byte) time.hour, (byte) time.minute, 0, 0, zIs24HourFormat ? 1 : 0, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, 0);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(zk.this.f12938m);
            zk.this.f12936k = 5;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zk zkVar = zk.this;
            int i2 = zkVar.f12936k - 1;
            zkVar.f12936k = i2;
            if (i2 <= 0) {
                l0.b0.p0(zkVar.f12938m);
                zk.this.f12936k = 5;
                return;
            }
            if (u0.b.f17301a0 == 1) {
                int i3 = pt.f9191a;
                if (i3 == 2490812) {
                    z.k.s(227, 2, 36, 3, 24);
                } else if (i3 == 2556348) {
                    z.k.s(227, 2, 36, 5, 24);
                } else {
                    if (i3 != 2621884) {
                        return;
                    }
                    z.k.s(227, 2, 36, 6, 24);
                }
            }
        }
    }

    public static void a3() {
        int[] iArr = new int[15];
        for (int i2 = 0; i2 < 15; i2++) {
            iArr[i2] = 32;
        }
        iArr[0] = 13;
        iArr[1] = 225;
        iArr[2] = b3();
        int i3 = u0.b.D;
        if (i3 == 1) {
            int i4 = w0.d.f17791h;
            if (i4 - 65536 == 0 || 1 == i4 - 65536 || 2 == i4 - 65536) {
                iArr[3] = 48;
                int i5 = w0.d.f17793j;
                if (i5 % 6 != 0 || i5 == 0) {
                    iArr[4] = ((i5 & 255) % 6) + 48;
                } else {
                    iArr[4] = 54;
                }
                if (iArr[4] == 0) {
                    iArr[4] = 54;
                }
                int i6 = w0.d.f17792i;
                iArr[6] = i6 / 10000 == 0 ? (i6 / 10000) + 32 : (i6 / 10000) + 48;
                iArr[7] = ((i6 % 10000) / 1000) + 48;
                iArr[8] = ((i6 % 1000) / 100) + 48;
                iArr[9] = 46;
                iArr[10] = ((i6 % 100) / 10) + 48;
            } else {
                iArr[3] = 48;
                int i7 = w0.d.f17793j;
                if (i7 % 6 != 0 || i7 == 0) {
                    iArr[4] = ((i7 & 255) % 6) + 48;
                } else {
                    iArr[4] = 54;
                }
                if (iArr[4] == 0) {
                    iArr[4] = 54;
                }
                int i8 = w0.d.f17792i;
                if (i8 >= 1000) {
                    iArr[6] = (i8 / 1000) + 48;
                    iArr[7] = ((i8 % 1000) / 100) + 48;
                    iArr[8] = ((i8 % 100) / 10) + 48;
                    iArr[9] = (i8 % 10) + 48;
                } else {
                    iArr[6] = (i8 / 100) + 48;
                    iArr[7] = ((i8 % 100) / 10) + 48;
                    iArr[8] = (i8 % 10) + 48;
                }
            }
        } else if (i3 == 2) {
            int i9 = h0.c.P;
            iArr[7] = ((i9 / 60) / 10) + 48;
            iArr[8] = ((i9 / 60) % 10) + 48;
            iArr[9] = ((i9 % 60) / 10) + 48;
            iArr[10] = ((i9 % 60) % 10) + 48;
        } else if (i3 != 3) {
            switch (i3) {
                case 8:
                case 9:
                case 10:
                    if (u0.b.v3 != 0) {
                        int i10 = u0.b.u3;
                        iArr[3] = ((i10 / 100) % 10) + 48;
                        iArr[4] = ((i10 / 10) % 10) + 48;
                        iArr[5] = (i10 % 10) + 48;
                        iArr[6] = 32;
                        int i11 = u0.b.w3;
                        iArr[7] = ((i11 / 60) / 10) + 48;
                        iArr[8] = ((i11 / 60) % 10) + 48;
                        iArr[9] = ((i11 % 60) / 10) + 48;
                        iArr[10] = ((i11 % 60) % 10) + 48;
                    }
                    break;
            }
        } else {
            int i12 = h0.c.J;
            iArr[3] = ((i12 / 100) % 10) + 48;
            iArr[4] = ((i12 / 10) % 10) + 48;
            iArr[5] = (i12 % 10) + 48;
        }
        int[] iArr2 = new int[16];
        iArr2[0] = 227;
        int i13 = 0;
        while (i13 < 15) {
            int i14 = i13 + 1;
            iArr2[i14] = (byte) iArr[i13];
            i13 = i14;
        }
        z.k.s(iArr2);
    }

    public static byte b3() {
        int i2 = u0.b.D;
        byte b2 = 3;
        if (i2 == 1) {
            int i3 = w0.d.f17791h;
            if (i3 - 65536 == 0) {
                b2 = 1;
            } else if (1 == i3 - 65536) {
                b2 = 2;
            } else if (2 != i3 - 65536) {
                if (i3 + 0 == 0) {
                    b2 = 4;
                } else {
                    b2 = 1 == i3 - 0 ? (byte) 5 : (byte) 0;
                }
            }
        } else if (i2 == 2) {
            b2 = 10;
        } else if (i2 != 3) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    b2 = 13;
                    break;
                default:
                    b2 = DhcpPacket.DHCP_HOST_NAME;
                    break;
            }
        } else {
            b2 = -123;
        }
        if (u0.b.f17301a0 == 0) {
            return (byte) 0;
        }
        return b2;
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
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        otVar.f8827d = 0;
        otVar.f8832i = 0;
        otVar.f8825b = 0;
        u0.c.f17381m.a(this.f12937l, 1);
        st.A(this.f12935j);
        st.A(f12926n);
        w0.e.f17810a.a(f12926n, 1);
        w0.e.f17814e.a(f12926n, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int[][] iArr2;
        byte b2 = bArr[i2 + 1];
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 33) {
            this.f12931f = bArr[i2 + 2] & 255;
            byte b3 = bArr[i2 + 3];
            int i8 = 0;
            while (true) {
                iArr = this.f12932g;
                if (i8 >= iArr.length) {
                    break;
                }
                int i9 = this.f12931f;
                if (i9 == iArr[i8][0]) {
                    if (i9 == 0) {
                        break;
                    }
                    this.f12930e = i8;
                    break;
                }
                i8++;
            }
            if ((b3 & 255) != 0) {
                if (i8 < iArr.length) {
                    l0.b0.l0(iArr[i8][1], 0);
                    return;
                }
                return;
            }
            int i10 = this.f12930e;
            if (i10 < iArr.length) {
                i4 = 255;
                if (i10 != 255) {
                    l0.b0.l0(iArr[i10][1], 1);
                }
            } else {
                i4 = 255;
            }
            this.f12930e = i4;
            return;
        }
        if (b2 != 49) {
            if (b2 == 65) {
                u0.d.R2(l0.c0.Q0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.Q0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.Q0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.Q0(bArr[i2 + 5] & 255));
                int i11 = i2 + 6;
                int i12 = bArr[i11] & 255;
                int i13 = i2 + 7;
                int i14 = bArr[i13] & 255;
                int i15 = i2 + 8;
                int i16 = bArr[i15] & 255;
                int i17 = i2 + 9;
                int i18 = bArr[i17] & 255;
                if (i12 == 255 && i14 == 255 && i16 == 255 && i18 == 255) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i12 || l0.c0.f13058h != i14 || l0.c0.f13059i != i16 || l0.c0.f13060j != i18) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i12;
                l0.c0.f13058h = i14;
                l0.c0.f13059i = i16;
                l0.c0.f13060j = i18;
                u0.d.D2(l0.c0.Q0(bArr[i11] & 255));
                u0.d.E2(l0.c0.Q0(bArr[i13] & 255));
                u0.d.F2(l0.c0.Q0(bArr[i15] & 255));
                u0.d.G2(l0.c0.Q0(bArr[i17] & 255));
                return;
            }
            if (b2 != 17) {
                if (b2 != 18) {
                    return;
                }
                byte b4 = bArr[i2 + 4];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (b4 >> 7) & 1);
                    st.z0(1, (b4 >> 6) & 1);
                } else {
                    st.z0(1, (b4 >> 7) & 1);
                    st.z0(2, (b4 >> 6) & 1);
                }
                st.z0(3, (b4 >> 5) & 1);
                st.z0(4, (b4 >> 4) & 1);
                st.z0(5, (b4 >> 3) & 1);
                st.z0(0, (b4 >> 2) & 1);
                return;
            }
            byte b5 = bArr[i2 + 5];
            this.f12928c = bArr[i2 + 4] & 255;
            int i19 = 0;
            while (true) {
                iArr2 = this.f12929d;
                if (i19 >= iArr2.length) {
                    break;
                }
                int i20 = this.f12928c;
                if (i20 == iArr2[i19][0]) {
                    if (i20 == 0) {
                        break;
                    }
                    this.f12927b = i19;
                    break;
                }
                i19++;
            }
            if ((b5 & 255) == 0) {
                int i21 = this.f12927b;
                if (i21 < iArr2.length && i21 != 255) {
                    l0.b0.l0(iArr2[i21][1], 1);
                }
                this.f12927b = 255;
            } else if (i19 < iArr2.length) {
                l0.b0.l0(iArr2[i19][1], 0);
            }
            st.i(bArr[i2 + 9] & 255, bArr[i2 + 8] & 255, true, 540);
            return;
        }
        int i22 = i2 + 2;
        byte b6 = bArr[i22];
        byte b7 = bArr[i2 + 3];
        byte b8 = bArr[i2 + 4];
        byte b9 = bArr[i2 + 6];
        byte b10 = bArr[i2 + 7];
        st.z0(37, (b6 >> 7) & 1);
        st.z0(10, (b6 >> 6) & 1);
        st.z0(13, (b6 >> 3) & 1);
        st.z0(62, (b6 >> 2) & 1);
        st.z0(11, (b7 >> 6) & 1);
        st.z0(12, (b7 >> 4) & 1);
        st.z0(16, (b8 >> 5) & 1);
        st.z0(65, (b8 >> 4) & 1);
        st.z0(29, (b8 >> 0) & 3);
        st.z0(30, (b8 >> 2) & 3);
        if (b9 != 3) {
            if (b9 == 5) {
                i5 = 0;
                i7 = 1;
            } else if (b9 != 6) {
                switch (b9) {
                    case 11:
                        i7 = 0;
                        i6 = 0;
                        i5 = 1;
                        break;
                    case 12:
                        i6 = 0;
                        i5 = 1;
                        i7 = 1;
                        break;
                    case 13:
                        i7 = 0;
                        i5 = 1;
                        i6 = 1;
                        break;
                    case 14:
                        i5 = 1;
                        i7 = i5;
                        break;
                    default:
                        i5 = 0;
                        i7 = i5;
                        break;
                }
            } else {
                i5 = 0;
                i7 = 0;
                i6 = 1;
            }
            i6 = i7;
        } else {
            i5 = 0;
            i6 = 0;
            i7 = 1;
        }
        st.z0(18, i5);
        st.z0(20, i7);
        st.z0(19, i6);
        st.z0(21, b10);
        int i23 = i2 + 8;
        int i24 = bArr[i23] & 255;
        int i25 = i2 + 9;
        int i26 = bArr[i25] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i24 = bArr[i25] & 255;
            i26 = bArr[i23] & 255;
        }
        if (i24 == 254) {
            st.z0(27, -2);
        } else if (i24 != 255) {
            st.z0(27, i24 * 5);
        } else {
            st.z0(27, -3);
        }
        if (i26 == 254) {
            st.z0(28, -2);
        } else if (i26 != 255) {
            st.z0(28, i26 * 5);
        } else {
            st.z0(28, -3);
        }
        int i27 = bArr[i2 + 13] & 255;
        int i28 = (bArr[i22] >> 7) & 1;
        if (i27 == 0) {
            u0.d.A3(0);
        } else {
            u0.d.B3(i28 == 1 ? (268435456 | ((i27 * 9) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR)) & (-1) : (i27 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f12935j);
        st.r0(f12926n);
        w0.e.f17810a.d(f12926n);
        w0.e.f17814e.d(f12926n);
        u0.c.f17381m.d(this.f12937l);
        l0.b0.p0(this.f12938m);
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
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 2, 61, iArr[0], iArr[1]);
    }
}
