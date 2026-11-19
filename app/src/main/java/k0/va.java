package k0;

import android.drm.DrmManagerClient;
import android.media.videoeditor.MediaProperties;
import android.net.dhcp.DhcpPacket;
import android.os.BatteryStats;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class va extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11278b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f11286j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte f11287k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11279c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11280d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{19, 34}, new int[]{20, 35}, new int[]{23, 12}, new int[]{136, 2}, new int[]{21, 6}, new int[]{22, 29}, new int[]{129, 5}, new int[]{130, 1}, new int[]{131, 54}, new int[]{132, 1}, new int[]{133, 6}, new int[]{134, 58}, new int[]{135, 19}, new int[]{136, 8}, new int[]{137, 7}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f11281e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f11282f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f11283g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f11284h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f11285i = new d();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f11288l = new e();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f11289m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11290n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int[] f11291o = {34, 204};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11292p = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 1) {
                int i2 = w0.d.f17792i;
                int i3 = w0.d.f17791h;
                if (i3 - 65536 != 0 && 1 != i3 - 65536 && 2 != i3 - 65536) {
                    z.k.s(227, -123, 3, 1, (i2 >> 8) & 255, i2 & 255);
                } else {
                    int i4 = w0.d.f17792i / 10;
                    z.k.s(227, -123, 3, 0, (i4 >> 8) & 255, i4 & 255);
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(va.this.f11284h);
            va.this.f11282f = (byte) 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            va vaVar = va.this;
            byte b2 = (byte) (vaVar.f11282f - 1);
            vaVar.f11282f = b2;
            if (b2 <= 0) {
                l0.b0.p0(vaVar.f11284h);
                va.this.f11282f = (byte) 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                va.this.a3(37);
                va.this.a3(51);
                va.this.a3(85);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            va.this.c3(u0.b.N3);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / DateUtils.MINUTE_IN_MILLIS;
            int i2 = !DateFormat.is24HourFormat(App.c()) ? 1 : 0;
            if (va.this.f11289m == millis && va.this.f11290n == i2) {
                return;
            }
            va.this.f11289m = millis;
            va.this.f11290n = i2;
            byte b2 = (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN);
            byte b3 = (byte) (time.month + 1);
            byte b4 = (byte) time.monthDay;
            va.this.f11286j = (byte) time.hour;
            va.this.f11287k = (byte) time.minute;
            if (pt.f9191a == 262470) {
                z.k.s(227, -124, 5, b2, b3, b4, va.this.f11286j, va.this.f11287k);
            } else {
                z.k.s(227, -126, 3, va.this.f11286j, va.this.f11287k, (byte) va.this.b3());
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        st.A(this.f11288l);
        u0.c.f17392x.a(this.f11285i, 1);
        u0.c.f17381m.a(this.f11283g, 1);
        int i2 = pt.f9191a;
        if (i2 == 196934) {
            if (App.c().getResources().getConfiguration().orientation == 1) {
                this.f8513a.f8824a = new String[]{"com.syu.canbus"};
            } else {
                this.f8513a.f8824a = null;
            }
            ot otVar = this.f8513a;
            otVar.f8828e = 0;
            otVar.f8829f = 1;
            otVar.f8830g = 1;
            return;
        }
        if (i2 == 262470) {
            ot otVar2 = this.f8513a;
            otVar2.f8824a = new String[]{"com.syu.canbus"};
            otVar2.f8828e = 1;
            otVar2.f8829f = 0;
            otVar2.f8830g = 1;
            st.A(this.f11281e);
            return;
        }
        ot otVar3 = this.f8513a;
        otVar3.f8824a = new String[]{"com.syu.canbus"};
        otVar3.f8828e = 1;
        otVar3.f8829f = 0;
        otVar3.f8830g = 0;
        otVar3.f8838o = 1;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int[][] iArr;
        int i7;
        int[][] iArr2;
        byte b2 = bArr[i2];
        if (b2 == 29) {
            if (pt.a()) {
                u0.d.D2(l0.c0.S0(bArr[i2 + 2] & 255));
                u0.d.E2(l0.c0.S0(bArr[i2 + 3] & 255));
                u0.d.F2(l0.c0.S0(bArr[i2 + 4] & 255));
                u0.d.G2(l0.c0.S0(bArr[i2 + 5] & 255));
                return;
            }
            return;
        }
        if (b2 == 30) {
            if (pt.a()) {
                u0.d.R2(l0.c0.S0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.S0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.S0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.S0(bArr[i2 + 5] & 255));
                return;
            }
            return;
        }
        if (b2 == 41) {
            if (pt.a()) {
                int i8 = pt.f9191a;
                if (i8 == 326) {
                    st.m(bArr[i2 + 3], bArr[i2 + 2], 32795, true, 5180);
                    return;
                }
                if (i8 == 196934 || i8 == 262470) {
                    int i9 = i2 + 3;
                    if ((bArr[i9] & 128) != 0) {
                        st.j(bArr[i2 + 2], bArr[i9] & DhcpPacket.DHCP_DOMAIN_NAME, 0, MediaProperties.HEIGHT_360);
                        return;
                    } else {
                        int i10 = 4096 - ((bArr[i2 + 2] & 255) | ((bArr[i9] << 8) & BatteryStats.HistoryItem.STATE_PHONE_STATE_MASK));
                        st.i(i10 & 255, (i10 >> 8) & 15, true, MediaProperties.HEIGHT_360);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 51) {
            st.z0(102, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
            st.z0(103, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
            st.z0(104, ((bArr[i2 + 6] & 255) << 8) | (bArr[i2 + 7] & 255));
            st.z0(105, bArr[i2 + 8] & 255);
            return;
        }
        if (b2 == 53) {
            int i11 = bArr[i2 + 2] & 255;
            int i12 = bArr[i2 + 3] & 255;
            int i13 = bArr[i2 + 4] & 255;
            st.z0(1032, (i11 << 8) | i12);
            st.z0(1031, i13);
            return;
        }
        if (b2 == 83) {
            st.z0(107, bArr[i2 + 2] & 255);
            st.z0(108, bArr[i2 + 3] & 255);
            st.z0(109, bArr[i2 + 4] & 255);
            st.z0(110, bArr[i2 + 5] & 255);
            st.z0(111, bArr[i2 + 6] & 255);
            st.z0(112, bArr[i2 + 7] & 255);
            st.z0(113, bArr[i2 + 8] & 255);
            st.z0(114, bArr[i2 + 10] & 255);
            return;
        }
        if (b2 != 85) {
            switch (b2) {
                case 32:
                    if (pt.a()) {
                        int i14 = bArr[i2 + 2] & 255;
                        this.f11279c = i14;
                        int i15 = 0;
                        while (true) {
                            iArr = this.f11280d;
                            if (i15 < iArr.length) {
                                int i16 = this.f11279c;
                                if (i16 != iArr[i15][0]) {
                                    i15++;
                                } else if (i16 != 0) {
                                    this.f11278b = i15;
                                }
                            }
                        }
                        if (i14 != 0 && (i7 = this.f11278b) < iArr.length) {
                            l0.b0.l0(iArr[i7][1], 0);
                            l0.b0.l0(this.f11280d[this.f11278b][1], 1);
                            break;
                        }
                    }
                    break;
                case 33:
                    byte b3 = bArr[i2 + 2];
                    if (b3 == 6) {
                        o1.u.v();
                    }
                    if (pt.a()) {
                        byte b4 = bArr[i2 + 3];
                        this.f11279c = (b3 | 128) & 255;
                        int i17 = 0;
                        while (true) {
                            iArr2 = this.f11280d;
                            if (i17 < iArr2.length) {
                                int i18 = this.f11279c;
                                if (i18 != iArr2[i17][0]) {
                                    i17++;
                                } else if (i18 != 0) {
                                    this.f11278b = i17;
                                }
                            }
                        }
                        if ((b4 & 255) == 0) {
                            if (i17 <= iArr2.length) {
                                l0.b0.l0(iArr2[this.f11278b][1], 1);
                            }
                        } else if (i17 < iArr2.length) {
                            l0.b0.l0(iArr2[i17][1], 0);
                        }
                    }
                    break;
                case 34:
                    if (pt.a()) {
                        u0.d.R2(l0.c0.T0(bArr[i2 + 2] & 255));
                        u0.d.S2(l0.c0.T0(bArr[i2 + 3] & 255));
                        u0.d.T2(l0.c0.T0(bArr[i2 + 4] & 255));
                        u0.d.U2(l0.c0.T0(bArr[i2 + 5] & 255));
                    }
                    break;
                case 35:
                    if (pt.a()) {
                        u0.d.D2(l0.c0.T0(bArr[i2 + 2] & 255));
                        u0.d.E2(l0.c0.T0(bArr[i2 + 3] & 255));
                        u0.d.F2(l0.c0.T0(bArr[i2 + 4] & 255));
                        u0.d.G2(l0.c0.T0(bArr[i2 + 5] & 255));
                    }
                    break;
                case 36:
                    byte b5 = bArr[i2 + 2];
                    if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                        st.z0(1, (b5 >> 7) & 1);
                        st.z0(2, (b5 >> 6) & 1);
                    } else {
                        st.z0(1, (b5 >> 6) & 1);
                        st.z0(2, (b5 >> 7) & 1);
                    }
                    st.z0(3, (b5 >> 4) & 1);
                    st.z0(4, (b5 >> 5) & 1);
                    st.z0(5, (b5 >> 3) & 1);
                    st.z0(0, (b5 >> 2) & 1);
                    break;
                case 37:
                    st.z0(98, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
                    st.z0(99, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
                    st.z0(100, ((bArr[i2 + 6] & 255) << 8) | (bArr[i2 + 7] & 255));
                    st.z0(101, (bArr[i2 + 9] & 255) | ((bArr[i2 + 8] & 255) << 8));
                    break;
            }
            return;
        }
        int i19 = i2 + 2;
        byte b6 = bArr[i19];
        int i20 = i2 + 3;
        byte b7 = bArr[i20];
        byte b8 = bArr[i2 + 4];
        byte b9 = bArr[i2 + 6];
        byte b10 = bArr[i2 + 7];
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b6 = bArr[i20];
            b7 = bArr[i19];
        }
        if (b6 == 16) {
            st.z0(27, -2);
        } else if (b6 == 80) {
            st.z0(27, -3);
        } else if (b6 < 30 || b6 > 64) {
            st.z0(27, -1);
        } else {
            st.z0(27, ((b6 - 30) * 5) + 150);
        }
        if (b7 == 16) {
            st.z0(28, -2);
        } else if (b7 == 80) {
            st.z0(28, -3);
        } else if (b7 < 30 || b7 > 64) {
            st.z0(28, -1);
        } else {
            st.z0(28, ((b7 - 30) * 5) + 150);
        }
        st.z0(21, b8 & DhcpPacket.DHCP_DOMAIN_NAME);
        switch ((b8 >> 4) & 15) {
            case 1:
                i4 = 0;
                i5 = 0;
                i6 = 1;
                break;
            case 2:
                i4 = 0;
                i6 = 1;
                i5 = i6;
                break;
            case 3:
                i4 = 0;
                i6 = 0;
                i5 = 1;
                break;
            case 4:
                i6 = 0;
                i4 = 1;
                i5 = 1;
                break;
            case 5:
                i5 = 0;
                i4 = 1;
                i6 = 1;
                break;
            case 6:
                i6 = 0;
                i5 = 0;
                i4 = 1;
                break;
            case 7:
                i4 = 1;
                i6 = i4;
                i5 = i6;
                break;
            default:
                i4 = 0;
                i6 = i4;
                i5 = i6;
                break;
        }
        st.z0(18, i4);
        st.z0(19, i6);
        st.z0(20, i5);
        st.z0(13, b9 & 1);
        st.z0(11, (b9 >> 1) & 1);
        st.z0(62, (b9 >> 2) & 1);
        st.z0(12, (b9 >> 3) & 1);
        st.z0(53, (b9 >> 4) & 1);
        st.z0(65, (b9 >> 5) & 1);
        st.z0(16, (b9 >> 6) & 1);
        st.z0(15, (b9 >> 7) & 1);
        int i21 = b10 & 255;
        if (i21 == 255 || i21 == 0) {
            u0.d.A3(0);
        } else {
            u0.d.A3((i21 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f11288l);
        u0.c.f17392x.d(this.f11285i);
        u0.c.f17381m.d(this.f11283g);
        l0.b0.p0(this.f11284h);
        st.r0(this.f11281e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 115) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            a3(36);
            a3(37);
            a3(48);
            a3(50);
            a3(51);
            return;
        }
        if (i2 != 1) {
            if (i2 == 2 && T2(iArr, 2)) {
                z.k.s(227, -125, 2, (byte) iArr[0], (byte) iArr[1]);
                return;
            }
            return;
        }
        if (T2(iArr, 2)) {
            int i3 = this.f11292p + 1;
            this.f11292p = i3;
            int i4 = i3 % 2;
            this.f11292p = i4;
            z.k.s(227, 51, 4, (byte) iArr[0], this.f11291o[i4], 0, 0);
        }
    }

    public final void a3(int i2) {
        z.k.s(227, -112, 2, (byte) i2, 0);
    }

    public final int b3() {
        int i2 = u0.b.N3;
        if (i2 == 1) {
            return 0;
        }
        return i2 == 2 ? 1 : 2;
    }

    public final void c3(int i2) {
        if (pt.f9191a != 262470) {
            z.k.s(227, 50, 3, this.f11286j, this.f11287k, (byte) b3());
        } else if (i2 == 1 || i2 == 2) {
            z.k.s(227, -126, 2, 8, 0);
        } else {
            z.k.s(227, -126, 2, 8, 1);
        }
    }
}
