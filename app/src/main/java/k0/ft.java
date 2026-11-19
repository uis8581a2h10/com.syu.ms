package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.text.format.Time;
import app.App;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public class ft extends nt implements o1.r {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f5472v = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f5474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f5475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f5476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f5477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f5478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f5479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f5480i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f5481j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte f5482k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5483l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5484m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5485n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5486o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o1.g0 f5473b = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int[] f5487p = {2, 3, 4, 5, 1, 6, 7, 0};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5488q = 7;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f5489r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f5490s = new b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f5491t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5492u = -1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!ft.f5472v) {
                st.z0(104, ft.this.f5473b.b(1, 0));
                st.z0(112, ft.this.f5473b.b(5, 0));
                st.z0(99, ft.this.f5473b.b(2, 0));
                st.z0(111, ft.this.f5473b.b(4, 0));
                z.k.s(227, 44, ft.this.f5473b.b(3, 0));
                z.k.s(227, 45, ft.this.f5473b.b(4, 0));
                z.k.s(227, 43, ft.this.f5473b.b(1, 0));
                z.k.s(227, 42, ft.this.f5473b.b(5, 0));
                return;
            }
            st.z0(107, 0);
            st.z0(104, 1);
            st.z0(112, 1);
            st.z0(99, 1);
            st.z0(111, 1);
            z.k.s(227, 45, 1);
            z.k.s(227, 43, 1);
            z.k.s(227, 42, 1);
            boolean unused = ft.f5472v = false;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Time f5494a = new Time();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            this.f5494a = time;
            time.setToNow();
            long millis = this.f5494a.toMillis(false) / DateUtils.MINUTE_IN_MILLIS;
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (ft.this.f5491t == millis && ft.this.f5492u == zIs24HourFormat) {
                return;
            }
            ft.this.f5491t = millis;
            ft.this.f5492u = zIs24HourFormat ? 1 : 0;
            Time time2 = this.f5494a;
            z.k.s(227, 36, (byte) time2.hour, (byte) time2.minute, (byte) time2.second);
        }
    }

    public static Process h3() {
        File file = new File("/system/xbin/ru");
        return file.exists() ? Runtime.getRuntime().exec(file.getAbsolutePath()) : Runtime.getRuntime().exec("su");
    }

    public static Process i3(String str) throws Throwable {
        Process processH3 = h3();
        DataOutputStream dataOutputStream = null;
        try {
            DataOutputStream dataOutputStream2 = new DataOutputStream(processH3.getOutputStream());
            try {
                dataOutputStream2.writeBytes(str + "\n");
                dataOutputStream2.writeBytes("exit $?\n");
                try {
                    dataOutputStream2.close();
                } catch (IOException unused) {
                }
                return processH3;
            } catch (Throwable th) {
                th = th;
                dataOutputStream = dataOutputStream2;
                if (dataOutputStream != null) {
                    try {
                        dataOutputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void l3() throws InterruptedException {
        i3("chmod 666 /dev/alarm").waitFor();
    }

    public static void m3(int i2, int i3) {
        try {
            l3();
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, i2);
            calendar.set(12, i3);
            long timeInMillis = calendar.getTimeInMillis();
            if (timeInMillis / 1000 < 2147483647L) {
                SystemClock.setCurrentTimeMillis(timeInMillis);
            }
            if (Calendar.getInstance().getTimeInMillis() - timeInMillis <= 1000) {
            } else {
                throw new IOException("failed to set Date.");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        st.A(this.f5490s);
        z.k.s(227, 39, 16);
        z.k.s(227, 39, 23);
        z.k.s(227, 39, 25);
        Time time = new Time(Time.getCurrentTimezone());
        time.setToNow();
        z.k.s(227, 36, (byte) time.hour, (byte) time.minute, (byte) time.second);
        this.f5473b.a();
        o1.m.a().postDelayed(this.f5489r, 2000L);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        switch (bArr[i2]) {
            case 16:
                byte b2 = bArr[i2 + 1];
                this.f5474c = b2;
                this.f5475d = bArr[i2 + 2];
                this.f5476e = bArr[i2 + 3];
                this.f5477f = bArr[i2 + 4];
                this.f5478g = bArr[i2 + 5];
                this.f5479h = bArr[i2 + 6];
                this.f5480i = bArr[i2 + 7];
                this.f5481j = bArr[i2 + 8];
                st.z0(85, b2 & 31);
                st.z0(30, this.f5475d & 1);
                st.z0(31, (this.f5475d >> 1) & 1);
                st.z0(32, (this.f5475d >> 2) & 1);
                st.z0(33, (this.f5475d >> 3) & 1);
                st.z0(34, (this.f5475d >> 4) & 1);
                st.z0(35, (this.f5475d >> 5) & 1);
                st.z0(36, (this.f5475d >> 6) & 1);
                st.z0(59, (this.f5475d >> 7) & 1);
                st.z0(7, ((this.f5476e << 8) & 65280) | (this.f5477f & 255));
                st.z0(37, ((this.f5478g << 8) & 65280) | (this.f5479h & 255));
                st.z0(38, this.f5480i & 255);
                st.z0(86, this.f5481j & 1);
                break;
            case 17:
                byte b3 = bArr[i2 + 1];
                this.f5474c = b3;
                this.f5475d = bArr[i2 + 2];
                this.f5476e = bArr[i2 + 3];
                this.f5477f = bArr[i2 + 4];
                this.f5478g = bArr[i2 + 5];
                this.f5479h = bArr[i2 + 6];
                this.f5480i = bArr[i2 + 7];
                this.f5481j = bArr[i2 + 8];
                this.f5482k = bArr[i2 + 9];
                st.z0(39, b3 & 3);
                st.z0(100, this.f5475d & 3);
                st.z0(101, this.f5476e & 1);
                st.z0(92, this.f5477f & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(93, this.f5478g & 255);
                st.z0(102, this.f5479h & 1);
                st.z0(114, this.f5481j & 1);
                break;
            case 18:
                st.z0(8, ((bArr[i2 + 5] & 255) | ((bArr[i2 + 4] << 8) & 65280)) >> (-11999));
                break;
            case 19:
                byte b4 = bArr[i2 + 1];
                this.f5474c = b4;
                st.z0(40, b4 & 1);
                st.z0(41, (this.f5474c >> 1) & 1);
                st.z0(60, (this.f5474c >> 2) & 1);
                break;
            case 20:
                byte b5 = bArr[i2 + 1];
                this.f5474c = b5;
                byte b6 = bArr[i2 + 2];
                this.f5475d = b6;
                this.f5476e = bArr[i2 + 3];
                this.f5477f = bArr[i2 + 4];
                this.f5478g = bArr[i2 + 5];
                this.f5479h = bArr[i2 + 6];
                this.f5480i = bArr[i2 + 7];
                this.f5481j = bArr[i2 + 8];
                st.z0(42, ((b5 << 8) & 65280) | (b6 & 255));
                st.z0(43, this.f5476e & 1);
                st.z0(44, (this.f5476e >> 1) & 1);
                st.z0(45, (this.f5476e >> 2) & 3);
                st.z0(46, (this.f5476e >> 4) & 3);
                st.z0(61, (this.f5476e >> 6) & 1);
                st.z0(47, ((this.f5477f << 8) & 65280) | (this.f5478g & 255));
                st.z0(48, ((this.f5479h << 8) & 65280) | (this.f5480i & 255));
                st.z0(87, this.f5481j & 3);
                st.z0(88, (this.f5481j >> 2) & 15);
                break;
            case 21:
                byte b7 = bArr[i2 + 1];
                this.f5474c = b7;
                byte b8 = bArr[i2 + 2];
                this.f5475d = b8;
                byte b9 = bArr[i2 + 3];
                this.f5476e = b9;
                this.f5477f = bArr[i2 + 4];
                this.f5478g = bArr[i2 + 5];
                int i4 = (b7 * 3600) + (b8 * DhcpPacket.DHCP_VENDOR_CLASS_ID) + b9;
                if (!k3()) {
                    m3(this.f5474c, this.f5475d);
                    st.z0(49, i4);
                }
                int i5 = (this.f5477f * 5) + 25;
                int[] iArr = new int[1];
                if (i5 == 25) {
                    i5 = -1;
                }
                iArr[0] = i5;
                st.z0(50, iArr);
                int[] iArr2 = new int[1];
                byte b10 = this.f5478g;
                if (b10 > 10) {
                    b10 = 10;
                }
                iArr2[0] = b10;
                st.z0(51, iArr2);
                break;
            case 22:
                byte b11 = bArr[i2 + 1];
                this.f5474c = b11;
                this.f5475d = bArr[i2 + 2];
                this.f5476e = bArr[i2 + 3];
                st.z0(52, b11 & 1);
                st.z0(53, (this.f5474c >> 1) & 1);
                st.z0(54, (this.f5474c >> 2) & 1);
                st.z0(94, this.f5476e & 3);
                break;
            case 23:
                byte b12 = bArr[i2 + 1];
                this.f5474c = b12;
                this.f5475d = bArr[i2 + 2];
                this.f5476e = bArr[i2 + 3];
                this.f5477f = bArr[i2 + 4];
                this.f5478g = bArr[i2 + 5];
                this.f5479h = bArr[i2 + 6];
                this.f5480i = bArr[i2 + 7];
                st.z0(11, b12 & 7);
                st.z0(20, (this.f5474c >> 3) & 1);
                st.z0(12, (this.f5474c >> 7) & 1);
                st.z0(13, (this.f5475d >> 1) & 1);
                int i6 = (this.f5475d >> 2) & 7;
                this.f5483l = i6;
                if (i6 < 0) {
                    this.f5483l = 0;
                } else if (i6 > 7) {
                    this.f5483l = 7;
                }
                st.z0(18, this.f5483l);
                this.f5484m = 0;
                this.f5485n = 0;
                this.f5486o = 0;
                byte b13 = this.f5475d;
                int i7 = (b13 >> 5) & 7;
                if (i7 == 0) {
                    this.f5485n = 1;
                } else if (i7 == 1) {
                    this.f5485n = 1;
                    this.f5486o = 1;
                } else if (i7 == 2) {
                    this.f5486o = 1;
                } else if (i7 == 3) {
                    this.f5484m = 1;
                    this.f5486o = 1;
                }
                st.z0(17, (b13 >> 5) & 7);
                st.z0(14, this.f5484m);
                st.z0(15, this.f5485n);
                st.z0(16, this.f5486o);
                st.z0(19, this.f5476e + 36);
                st.z0(21, this.f5477f);
                st.z0(22, this.f5478g & 1);
                st.z0(103, this.f5479h & 1);
                st.z0(105, this.f5480i & 1);
                break;
            case 24:
                byte b14 = bArr[i2 + 1];
                this.f5474c = b14;
                this.f5475d = bArr[i2 + 2];
                this.f5476e = bArr[i2 + 3];
                this.f5477f = bArr[i2 + 4];
                this.f5478g = bArr[i2 + 5];
                this.f5479h = bArr[i2 + 6];
                this.f5480i = bArr[i2 + 7];
                this.f5481j = bArr[i2 + 8];
                if (pt.W == 0) {
                    st.z0(1, (b14 >> 7) & 1);
                    st.z0(2, this.f5475d & 1);
                } else {
                    st.z0(2, (b14 >> 7) & 1);
                    st.z0(1, this.f5475d & 1);
                }
                st.z0(4, (this.f5475d >> 1) & 1);
                st.z0(3, (this.f5475d >> 2) & 1);
                st.z0(5, (this.f5475d >> 3) & 1);
                st.z0(0, (this.f5475d >> 6) & 1);
                st.z0(55, (this.f5475d >> 7) & 1);
                st.z0(56, this.f5476e & 1);
                st.z0(89, this.f5477f & 3);
                st.z0(95, this.f5478g & 1);
                st.z0(96, this.f5479h & 3);
                st.z0(97, this.f5480i & 1);
                st.z0(106, this.f5481j & 1);
                break;
            case 25:
                byte b15 = bArr[i2 + 1];
                this.f5474c = b15;
                this.f5475d = bArr[i2 + 2];
                int i8 = b15 & DhcpPacket.DHCP_DOMAIN_NAME;
                this.f5488q = i8;
                if (i8 > 7) {
                    this.f5488q = 7;
                }
                st.z0(57, this.f5487p[this.f5488q]);
                st.z0(58, this.f5475d & 1);
                break;
            case 27:
                byte b16 = bArr[i2 + 1];
                this.f5474c = b16;
                this.f5475d = bArr[i2 + 2];
                st.z0(109, b16 & 127);
                st.z0(110, this.f5475d & DhcpPacket.DHCP_DOMAIN_NAME);
                break;
            case 28:
                byte b17 = bArr[i2 + 1];
                this.f5474c = b17;
                byte b18 = bArr[i2 + 2];
                this.f5475d = b18;
                st.z0(113, ((b18 & 255) << 8) | (b17 & 255));
                break;
            case 29:
                byte b19 = bArr[i2 + 1];
                this.f5474c = b19;
                st.z0(115, b19 & 1);
                if ((this.f5474c & 1) == 1) {
                    f5472v = true;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f5473b.j();
        st.r0(this.f5490s);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 150) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        switch (i2) {
            case 1:
                if (j3(iArr, 1)) {
                    if (iArr[0] > 7) {
                        iArr[0] = 6;
                    } else if (iArr[0] <= 0) {
                        iArr[0] = 1;
                    }
                    int i3 = 0;
                    while (true) {
                        int[] iArr2 = this.f5487p;
                        if (i3 >= iArr2.length) {
                            z.k.s(227, 32, this.f5488q);
                        } else {
                            if (iArr[0] == iArr2[i3]) {
                                this.f5488q = i3;
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 2:
                if (j3(iArr, 1)) {
                    int[] iArr3 = new int[3];
                    iArr3[0] = 227;
                    iArr3[1] = 35;
                    iArr3[2] = iArr[0] <= 0 ? 0 : 1;
                    z.k.s(iArr3);
                }
                break;
            case 3:
                if (j3(iArr, 1)) {
                    z.k.s(227, 37, iArr[0], iArr[1]);
                }
                break;
            case 4:
                if (j3(iArr, 1)) {
                    z.k.s(227, 38, iArr[0]);
                }
                break;
            case 5:
                if (j3(iArr, 1)) {
                    z.k.s(227, 39, iArr[0]);
                }
                break;
            case 6:
                if (j3(iArr, 1)) {
                    o1.b0.i("����������" + iArr[0]);
                    z.k.s(227, 40, iArr[0]);
                }
                break;
            case 7:
                if (j3(iArr, 3)) {
                    z.k.s(227, 36, iArr[0], iArr[1], iArr[2]);
                }
                break;
            case 8:
                if (j3(iArr, 1)) {
                    o1.b0.i("��ȫ��ʻ��" + iArr[0]);
                    z.k.s(227, 41, iArr[0]);
                }
                break;
            case 9:
                if (iArr != null && iArr.length > 0) {
                    st.z0(111, iArr[0]);
                    this.f5473b.e(4, iArr[0]);
                    z.k.s(227, 45, iArr[0]);
                    break;
                }
                break;
            case 10:
                if (iArr != null && iArr.length > 0) {
                    st.z0(99, iArr[0]);
                    this.f5473b.e(2, iArr[0]);
                    break;
                }
                break;
            case 11:
                if (iArr != null && iArr.length > 0) {
                    st.z0(112, iArr[0]);
                    this.f5473b.e(5, iArr[0]);
                    z.k.s(227, 42, iArr[0]);
                    break;
                }
                break;
            case 12:
                if (iArr != null && iArr.length > 0) {
                    st.z0(104, iArr[0]);
                    this.f5473b.e(1, iArr[0]);
                    z.k.s(227, 43, iArr[0]);
                    break;
                }
                break;
            case 13:
                if (iArr != null && iArr.length > 0) {
                    st.z0(107, iArr[0]);
                    this.f5473b.e(3, iArr[0]);
                    z.k.s(227, 44, iArr[0]);
                    break;
                }
                break;
            case 14:
                if (j3(iArr, 1)) {
                    z.k.s(227, 46, iArr[0]);
                }
                break;
        }
    }

    public final boolean j3(int[] iArr, int i2) {
        return iArr != null && iArr.length >= i2;
    }

    public boolean k3() {
        return Settings.System.getInt(App.c().getContentResolver(), "gps_auto_time", 1) == 1;
    }

    @Override // o1.r
    public void z1(byte[] bArr, int i2, int i3) {
        U2(bArr, i2, i3);
    }
}
