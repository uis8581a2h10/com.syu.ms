package k0;

import android.content.ContentResolver;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.dhcp.DhcpPacket;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.text.format.Time;
import android.util.Log;
import app.App;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public class jt extends nt implements o1.r {
    public static boolean M = false;
    public ut A;
    public Runnable B;
    public int C;
    public int D;
    public int E;
    public int F;
    public Runnable G;
    public Runnable H;
    public long I;
    public int J;
    public int K;
    public int L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ContentResolver f6993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f6994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f6995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f6996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f6997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f6998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f6999i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f7000j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte f7001k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte f7002l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte f7003m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte f7004n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte f7005o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public byte f7006p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public byte f7007q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public byte f7008r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte f7009s;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f7015y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f7016z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o1.g0 f6992b = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public byte f7010t = DhcpPacket.DHCP_DOMAIN_NAME;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int[] f7011u = {2, 3, 4, 5, 1, 6, 7, 0};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7012v = 7;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f7013w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f7014x = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            jt.this.f7016z = true;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            st.z0(73, jt.this.f6992b.b(15, 0));
            st.z0(93, jt.this.f6992b.b(5, 0));
            z.k.s(227, 32, jt.this.f6992b.b(5, 0));
            if (!jt.M) {
                st.z0(107, jt.this.f6992b.b(19, 0));
                st.z0(105, jt.this.f6992b.b(17, 0));
                z.k.s(227, 48, jt.this.f6992b.b(16, 0));
                st.z0(74, jt.this.f6992b.b(16, 0));
                st.z0(106, jt.this.f6992b.b(18, 0));
                z.k.s(227, 96, jt.this.f6992b.b(18, 0));
                return;
            }
            if (!jt.this.n3()) {
                Settings.System.putInt(jt.this.f6993c, "gps_auto_time", 1);
                Settings.Global.putInt(jt.this.f6993c, "auto_time", 1);
                Settings.Global.putInt(jt.this.f6993c, "auto_time_zone", 1);
            }
            z.k.s(227, 48, 1);
            st.z0(74, 1);
            jt.this.f6992b.e(16, 1);
            z.k.s(227, 49, 1);
            st.z0(66, 1);
            st.z0(105, 0);
            jt.this.f6992b.e(17, 0);
            st.z0(106, 1);
            z.k.s(227, 96, 1);
            jt.this.f6992b.e(18, 1);
            st.z0(107, 1);
            jt.this.f6992b.e(19, 1);
            boolean unused = jt.M = false;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            jt jtVar = jt.this;
            int i2 = jtVar.D + 1;
            jtVar.D = i2;
            if (i2 > 7) {
                jtVar.D = 0;
            }
            if (jtVar.C == 0) {
                jtVar.C = 1;
            } else {
                jtVar.C = 0;
            }
            int i3 = jtVar.E + 1;
            jtVar.E = i3;
            if (i3 > 30) {
                jtVar.E = 1;
            }
            Log.i("m1a", "server itest: " + jt.this.E);
            o1.m.a().postDelayed(jt.this.G, 10000L);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Time f7020a = new Time();

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            this.f7020a = time;
            time.setToNow();
            long millis = this.f7020a.toMillis(false) / DateUtils.MINUTE_IN_MILLIS;
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (jt.this.I == millis && jt.this.J == zIs24HourFormat) {
                return;
            }
            jt.this.I = millis;
            jt.this.J = zIs24HourFormat ? 1 : 0;
            Time time2 = this.f7020a;
            int i2 = time2.hour;
            int i3 = time2.minute;
            int i4 = time2.second;
        }
    }

    public jt() {
        ot otVar = this.f8513a;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 1;
        otVar.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42, 51, 52, 55, 57, 58};
        this.f7015y = 0;
        this.f7016z = true;
        this.B = new b();
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = new c();
        this.H = new d();
        this.I = -1L;
        this.J = -1;
        this.K = 0;
        this.L = 0;
    }

    public static Process k3() {
        File file = new File("/system/xbin/ru");
        return file.exists() ? Runtime.getRuntime().exec(file.getAbsolutePath()) : Runtime.getRuntime().exec("su");
    }

    public static Process l3(String str) throws Throwable {
        Process processK3 = k3();
        DataOutputStream dataOutputStream = null;
        try {
            DataOutputStream dataOutputStream2 = new DataOutputStream(processK3.getOutputStream());
            try {
                dataOutputStream2.writeBytes(str + "\n");
                dataOutputStream2.writeBytes("exit $?\n");
                try {
                    dataOutputStream2.close();
                } catch (IOException unused) {
                }
                return processK3;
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

    public static void p3() throws InterruptedException {
        l3("chmod 666 /dev/alarm").waitFor();
    }

    public static void q3(int i2, int i3) throws InterruptedException, IOException {
        p3();
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, i2);
        calendar.set(12, i3);
        calendar.set(13, 0);
        long timeInMillis = calendar.getTimeInMillis();
        if (timeInMillis / 1000 < 2147483647L) {
            SystemClock.setCurrentTimeMillis(timeInMillis);
        }
        if (Calendar.getInstance().getTimeInMillis() - timeInMillis > 1000) {
            throw new IOException("failed to set Time.");
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        super.O2(iArr);
        if (iArr == null || iArr.length < 2) {
            return;
        }
        int i2 = iArr[0];
        int i3 = iArr[1];
        if (i2 == 41) {
            int i4 = pt.f9203g[19];
            this.K = i4;
            if (i3 == 1) {
                if (i4 < 30) {
                    int i5 = i4 + 1;
                    this.K = i5;
                    h3(8, i5);
                    return;
                }
                return;
            }
            if (i4 > 0) {
                int i6 = i4 - 1;
                this.K = i6;
                h3(9, i6);
            }
            return;
        }
        if (i2 == 42) {
            int i7 = pt.f9203g[19];
            this.K = i7;
            if (i3 == 1) {
                if (i7 < 30) {
                    int i8 = i7 + 1;
                    this.K = i8;
                    h3(8, i8);
                    return;
                }
                return;
            }
            if (i7 > 0) {
                int i9 = i7 - 1;
                this.K = i9;
                h3(9, i9);
                return;
            }
            return;
        }
        if (i2 == 51) {
            this.K = pt.f9203g[27];
            if (i3 == 1) {
                i3(2);
                return;
            } else {
                i3(0);
                return;
            }
        }
        if (i2 == 52) {
            this.K = pt.f9203g[28];
            if (i3 == 1) {
                j3(2);
                return;
            } else {
                j3(0);
                return;
            }
        }
        if (i2 == 55) {
            int i10 = iArr[1] & 255;
            h3(8, i10 != 0 ? i10 == 255 ? 30 : (i10 * 2) - 35 : 0);
            return;
        }
        if (i2 == 57) {
            this.K = pt.f9203g[22];
            if (i3 == 1) {
                h3(4, 1);
                return;
            } else {
                h3(4, 0);
                return;
            }
        }
        if (i2 == 58) {
            int i11 = iArr[1] & 255;
            if (i11 <= 7) {
                h3(6, i11);
                return;
            }
            return;
        }
        switch (i2) {
            case 33:
                this.K = pt.f9203g[24];
                if (i3 != 1) {
                    h3(12, 1);
                } else {
                    h3(12, 0);
                }
                break;
            case 34:
                this.K = pt.f9203g[11];
                if (i3 != 1) {
                    h3(3, 0);
                } else {
                    h3(3, 1);
                }
                break;
            case 35:
                this.K = pt.f9203g[23];
                if (i3 != 1) {
                    h3(5, 0);
                } else {
                    h3(5, 1);
                }
                break;
            case 36:
                this.K = pt.f9203g[20];
                if (i3 != 1) {
                    h3(0, 0);
                } else {
                    h3(0, 1);
                }
                break;
            case 37:
                this.K = pt.f9203g[13];
                if (i3 != 1) {
                    h3(2, 0);
                } else {
                    h3(2, 1);
                }
                break;
            case 38:
                this.K = pt.f9203g[12];
                if (i3 != 1) {
                    h3(1, 0);
                } else {
                    h3(1, 1);
                }
                break;
            case 39:
                int i12 = pt.f9203g[18];
                this.K = i12;
                if (i3 == -2) {
                    if (i12 > 0) {
                        this.K = i12 - 1;
                    }
                    h3(7, this.K);
                } else if (i3 == -1) {
                    if (i12 < 7) {
                        this.K = i12 + 1;
                    }
                    h3(6, this.K);
                }
                break;
        }
    }

    @Override // k0.nt
    public void S2() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.syu.autotest.radio_recv");
        intentFilter.addAction("com.syu.autotest.media_recv");
        intentFilter.addAction("com.syu.autotest.bt_recv");
        intentFilter.addAction("com.syu.autotest.set_recv");
        intentFilter.addAction("net.easyconn.android.mirror.in");
        intentFilter.addAction("net.easyconn.android.mirror.out");
        intentFilter.addAction("net.easyconn.iphone.inner.mirror.in");
        intentFilter.addAction("net.easyconn.iphone.inner.mirror.out");
        intentFilter.addAction("net.easyconn.iphone.mirror.in");
        intentFilter.addAction("net.easyconn.iphone.mirror.out");
        intentFilter.addAction("net.easyconn.drivemode.checkstatus");
        this.A = new ut();
        App.c().registerReceiver(this.A, intentFilter);
        this.f7013w = a.i.k("ro.fyt.uiid", 0);
        st.A(this.H);
        new Time(Time.getCurrentTimezone()).setToNow();
        this.f6992b.a();
        this.f6993c = App.c().getContentResolver();
        if (this.f7013w == 6) {
            st.z0(61, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2;
        byte b3 = bArr[i2];
        boolean z2 = true;
        if (b3 == -86) {
            int i4 = i2 + 1;
            rt.o(bArr, i4, bArr[i4]);
        }
        switch (b3) {
            case 16:
                byte b4 = bArr[i2 + 1];
                this.f6994d = b4;
                this.f6995e = bArr[i2 + 2];
                this.f6996f = bArr[i2 + 3];
                this.f6997g = bArr[i2 + 4];
                this.f6998h = bArr[i2 + 5];
                this.f6999i = bArr[i2 + 6];
                this.f7000j = bArr[i2 + 7];
                this.f7001k = bArr[i2 + 8];
                this.f7002l = bArr[i2 + 9];
                this.f7003m = bArr[i2 + 10];
                this.f7004n = bArr[i2 + 11];
                this.f7005o = bArr[i2 + 12];
                st.z0(30, b4 & 3);
                st.z0(31, this.f6995e & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(1, this.f6996f & 1);
                st.z0(2, this.f6997g & 1);
                st.z0(0, this.f6998h & 1);
                st.z0(4, this.f6999i & 1);
                st.z0(3, this.f7000j & 1);
                st.z0(5, this.f7001k & 1);
                st.z0(13, this.f7002l & 1);
                st.z0(63, this.f7003m & 1);
                st.z0(62, this.f7004n & 1);
                st.z0(77, this.f7005o & 7);
                break;
            case 17:
                byte b5 = bArr[i2 + 1];
                this.f6994d = b5;
                this.f6995e = bArr[i2 + 2];
                this.f6996f = bArr[i2 + 3];
                this.f6997g = bArr[i2 + 4];
                this.f6998h = bArr[i2 + 5];
                this.f6999i = bArr[i2 + 6];
                this.f7000j = bArr[i2 + 7];
                this.f7001k = bArr[i2 + 8];
                this.f7002l = bArr[i2 + 9];
                this.f7003m = bArr[i2 + 10];
                this.f7004n = bArr[i2 + 11];
                st.z0(37, b5 & 7);
                st.z0(38, this.f6995e & 1);
                st.z0(39, this.f6996f & 7);
                st.z0(40, this.f6997g & 7);
                st.z0(41, this.f6998h & 7);
                st.z0(42, this.f6999i & 3);
                st.z0(43, this.f7000j & 255);
                st.z0(44, this.f7001k & 255);
                st.z0(45, this.f7002l & 255);
                st.z0(46, this.f7003m & 255);
                st.z0(47, this.f7004n & 255);
                break;
            case 18:
                byte b6 = bArr[i2 + 1];
                this.f6994d = b6;
                this.f6995e = bArr[i2 + 2];
                st.z0(78, b6 & 7);
                if (this.f7013w != 6) {
                    st.z0(61, this.f6995e & 1);
                }
                break;
            case 19:
                byte b7 = bArr[i2 + 1];
                this.f6994d = b7;
                this.f6995e = bArr[i2 + 2];
                this.f6996f = bArr[i2 + 3];
                this.f6997g = bArr[i2 + 4];
                this.f6998h = bArr[i2 + 5];
                this.f6999i = bArr[i2 + 6];
                this.f7000j = bArr[i2 + 7];
                this.f7001k = bArr[i2 + 8];
                this.f7002l = bArr[i2 + 9];
                this.f7003m = bArr[i2 + 10];
                this.f7004n = bArr[i2 + 11];
                this.f7005o = bArr[i2 + 12];
                this.f7006p = bArr[i2 + 13];
                this.f7007q = bArr[i2 + 14];
                this.f7008r = bArr[i2 + 15];
                this.f7009s = bArr[i2 + 16];
                st.z0(11, b7 & 1);
                st.z0(23, this.f6995e & 1);
                st.z0(22, this.f6996f & 1);
                st.z0(12, this.f6997g & 3);
                st.z0(66, this.f6998h & 1);
                st.z0(24, this.f6999i & 1);
                st.z0(18, this.f7004n & 7);
                st.z0(17, this.f7005o & 7);
                st.z0(19, this.f7006p & 255);
                st.z0(26, this.f7007q & 255);
                st.z0(20, this.f7008r & 1);
                st.z0(108, this.f7000j & 1);
                if ((this.f7000j & 1) == 1) {
                    m3();
                }
                break;
            case 20:
                byte b8 = bArr[i2 + 1];
                this.f6994d = b8;
                this.f6995e = bArr[i2 + 2];
                st.z0(94, b8 & 255);
                st.z0(95, this.f6995e & 255);
                byte b9 = this.f6994d;
                if (b9 < 0 || b9 > 23 || (b2 = this.f6995e) < 0 || b2 > 59) {
                    this.f7014x = false;
                } else {
                    this.f7014x = true;
                }
                if (b9 == 0 && this.f6995e == 0) {
                    this.f7014x = false;
                }
                if (n3()) {
                    this.f7014x = false;
                }
                if (this.f7014x) {
                    this.f7014x = false;
                    try {
                        q3(this.f6994d, this.f6995e);
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        return;
                    } catch (InterruptedException e3) {
                        e3.printStackTrace();
                        return;
                    }
                }
                break;
            case 21:
                byte b10 = bArr[i2 + 1];
                this.f6994d = b10;
                this.f6995e = bArr[i2 + 2];
                this.f6996f = bArr[i2 + 3];
                this.f6997g = bArr[i2 + 4];
                st.z0(51, b10 & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(79, this.f6995e & 255);
                st.z0(60, this.f6996f & 1);
                st.z0(59, this.f6997g & 1);
                break;
            case 22:
                byte b11 = bArr[i2 + 1];
                this.f6994d = b11;
                this.f6995e = bArr[i2 + 2];
                st.z0(27, b11 & 3);
                st.z0(28, this.f6995e & 3);
                break;
            case 23:
                this.f6994d = bArr[i2 + 1];
                this.f6995e = bArr[i2 + 2];
                this.f6996f = bArr[i2 + 3];
                this.f6997g = bArr[i2 + 4];
                this.f6998h = bArr[i2 + 5];
                this.f6999i = bArr[i2 + 6];
                this.f7000j = bArr[i2 + 7];
                this.f7001k = bArr[i2 + 8];
                this.f7002l = bArr[i2 + 9];
                this.f7003m = bArr[i2 + 10];
                byte b12 = bArr[i2 + 11];
                this.f7004n = b12;
                this.f7005o = bArr[i2 + 12];
                this.f7006p = bArr[i2 + 13];
                this.f7007q = bArr[i2 + 14];
                this.f7008r = bArr[i2 + 15];
                this.f7009s = bArr[i2 + 16];
                st.z0(100, b12 & 3);
                st.z0(52, this.f6994d & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(82, this.f6995e & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(53, this.f6996f & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(80, this.f6997g & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(83, this.f6998h & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(25, this.f6999i & 255);
                st.z0(49, this.f7000j & 255);
                st.z0(81, this.f7001k & 255);
                st.z0(84, this.f7002l & 3);
                st.z0(71, this.f7003m & 1);
                st.z0(68, this.f7005o & 1);
                st.z0(101, this.f7006p & 1);
                st.z0(69, this.f7007q & 1);
                st.z0(70, this.f7008r & 1);
                st.z0(72, this.f7009s & 1);
                break;
            case 24:
                byte b13 = bArr[i2 + 1];
                this.f6994d = b13;
                this.f6995e = bArr[i2 + 2];
                this.f6996f = bArr[i2 + 3];
                this.f6997g = bArr[i2 + 4];
                this.f6998h = bArr[i2 + 5];
                st.z0(85, b13 & 255);
                st.z0(87, this.f6995e & 255);
                st.z0(86, this.f6996f & 255);
                st.z0(89, this.f6997g & 255);
                st.z0(88, this.f6998h & 255);
                int i5 = (int) (((double) (((this.f6997g & 255) << 8) | (this.f6998h & 255))) * 0.0625d);
                int i6 = this.f7013w;
                if (i6 == 4 || i6 == 5 || i6 == 6) {
                    boolean z3 = i5 >= 5;
                    if (i5 >= 5) {
                        u0.d.x0(0);
                        z2 = false;
                    } else if (i5 < 5) {
                        u0.d.x0(1);
                    } else {
                        z2 = z3;
                    }
                    if (z2 != rt.f10035d || this.f7016z) {
                        this.f7016z = false;
                        o1.l.a().postDelayed(new a(), 3000L);
                        this.f7015y = i5;
                        rt.f10035d = z2;
                        if (!z2) {
                            App.c().sendBroadcast(new Intent("net.easyconn.drivemode.opened"));
                        } else {
                            App.c().sendBroadcast(new Intent("net.easyconn.drivemode.closed"));
                        }
                    }
                } else if (i5 > 15) {
                    u0.d.x0(0);
                } else if (i5 < 13) {
                    u0.d.x0(1);
                }
                break;
            case 25:
                byte b14 = bArr[i2 + 1];
                this.f6994d = b14;
                this.f6995e = bArr[i2 + 2];
                this.f6996f = bArr[i2 + 3];
                this.f6997g = bArr[i2 + 4];
                st.z0(97, b14 & 255);
                st.z0(96, this.f6995e & 255);
                st.z0(99, this.f6996f & 255);
                st.z0(98, this.f6997g & 255);
                break;
            case 26:
                byte b15 = bArr[i2 + 1];
                this.f6994d = b15;
                this.f6995e = bArr[i2 + 2];
                st.z0(103, b15 & 1);
                st.z0(104, this.f6995e & 1);
                break;
            case 27:
                byte b16 = bArr[i2 + 1];
                this.f6994d = b16;
                this.f6995e = bArr[i2 + 2];
                st.z0(57, b16 & 127);
                st.z0(58, this.f6995e & DhcpPacket.DHCP_DOMAIN_NAME);
                break;
            case 28:
                byte b17 = bArr[i2 + 1];
                this.f6994d = b17;
                st.z0(102, b17 & 7);
                break;
            case 29:
                int i7 = i2 + 1;
                if (this.f7010t != bArr[i7]) {
                    byte b18 = bArr[i7];
                    this.f6994d = b18;
                    this.f7010t = b18;
                    st.z0(90, b18 & 1);
                    if ((this.f6994d & 1) == 1) {
                        M = true;
                    }
                    o1.m.a().postDelayed(this.B, 500L);
                    break;
                }
                break;
            case 30:
                byte b19 = bArr[i2 + 1];
                this.f6994d = b19;
                if ((b19 & 1) != 1) {
                    st.z0(91, 0);
                } else {
                    st.z0(91, 1);
                    st.z0(91, 0);
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f6992b.j();
        if (this.A != null) {
            App.c().unregisterReceiver(this.A);
        }
        st.r0(this.H);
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
            case 0:
                if (o3(iArr, 2)) {
                    z.k.s(227, 37, iArr[0], iArr[1]);
                }
                break;
            case 1:
                if (o3(iArr, 2)) {
                    z.k.s(227, 38, iArr[0], iArr[1]);
                }
                break;
            case 2:
                if (o3(iArr, 2)) {
                    z.k.s(227, 39, iArr[0], iArr[1]);
                }
                break;
            case 3:
                if (o3(iArr, 1)) {
                    z.k.s(227, 40, iArr[0]);
                }
                break;
            case 4:
                if (o3(iArr, 1)) {
                    z.k.s(227, 42, iArr[0]);
                }
                break;
            case 5:
                if (iArr != null && iArr.length > 0) {
                    st.z0(64, iArr[0]);
                    this.f6992b.e(6, iArr[0]);
                    z.k.s(227, 43, iArr[0]);
                    break;
                }
                break;
            case 6:
                if (iArr != null && iArr.length > 0) {
                    st.z0(65, iArr[0]);
                    this.f6992b.e(7, iArr[0]);
                    z.k.s(227, 44, iArr[0]);
                    break;
                }
                break;
            case 7:
                if (o3(iArr, 1)) {
                    z.k.s(227, 49, iArr[0]);
                }
                break;
            case 8:
                if (iArr != null && iArr.length > 0) {
                    st.z0(67, iArr[0]);
                    this.f6992b.e(9, iArr[0]);
                    z.k.s(227, 41, iArr[0]);
                    break;
                }
                break;
            case 9:
                if (o3(iArr, 2)) {
                    z.k.s(227, 36, iArr[0], iArr[1]);
                }
                break;
            case 10:
                if (o3(iArr, 2)) {
                    z.k.s(227, 51, iArr[0], iArr[1]);
                }
                break;
            case 11:
                if (o3(iArr, 2)) {
                    z.k.s(227, 52, iArr[0], iArr[1]);
                }
                break;
            case 12:
                if (o3(iArr, 2)) {
                    z.k.s(227, 53, iArr[0], iArr[1]);
                }
                break;
            case 13:
                if (o3(iArr, 1)) {
                    z.k.s(227, 54, iArr[0]);
                }
                break;
            case 14:
                if (o3(iArr, 1)) {
                    z.k.s(227, 55, iArr[0]);
                }
                break;
            case 15:
                if (iArr != null && iArr.length > 0) {
                    st.z0(73, iArr[0]);
                    this.f6992b.e(15, iArr[0]);
                    break;
                }
                break;
            case 16:
                if (iArr != null && iArr.length > 0) {
                    st.z0(74, iArr[0]);
                    this.f6992b.e(16, iArr[0]);
                    z.k.s(227, 48, iArr[0]);
                    break;
                }
                break;
            case 17:
                if (o3(iArr, 2)) {
                    z.k.s(227, 64, iArr[0], iArr[1]);
                }
                break;
            case 18:
                if (o3(iArr, 1)) {
                    z.k.s(227, 80, iArr[0]);
                }
                break;
            case 19:
                if (o3(iArr, 1)) {
                    z.k.s(227, 81, iArr[0]);
                }
                break;
            case 20:
                if (o3(iArr, 2)) {
                    z.k.s(227, iArr[0], iArr[1]);
                }
                break;
            case 24:
                if (o3(iArr, 1)) {
                    z.k.s(227, 56, iArr[0]);
                }
                break;
            case 25:
                if (iArr != null && iArr.length > 0) {
                    st.z0(93, iArr[0]);
                    this.f6992b.e(5, iArr[0]);
                    z.k.s(227, 32, iArr[0]);
                    break;
                }
                break;
            case 26:
                if (iArr != null && iArr.length > 0) {
                    st.z0(105, iArr[0]);
                    this.f6992b.e(17, iArr[0]);
                    break;
                }
                break;
            case 27:
                if (iArr != null && iArr.length > 0) {
                    st.z0(106, iArr[0]);
                    this.f6992b.e(18, iArr[0]);
                    z.k.s(227, 96, iArr[0]);
                    break;
                }
                break;
            case 28:
                if (iArr != null && iArr.length > 0) {
                    st.z0(107, iArr[0]);
                    this.f6992b.e(19, iArr[0]);
                    break;
                }
                break;
        }
    }

    public final void h3(int i2, int i3) {
        z.k.s(227, 64, (byte) i2, (byte) i3);
    }

    public final void i3(int i2) {
        z.k.s(227, 80, (byte) i2);
    }

    public final void j3(int i2) {
        z.k.s(227, 81, (byte) i2);
    }

    public final void m3() {
        int i2 = pt.f9203g[107];
        Log.i("m1a", "HOME_ONOFF: " + i2);
        if (i2 == 0) {
            a.i.A();
        } else if (!o1.u.T("com.syu.home")) {
            a.i.A();
        } else {
            st.z0(91, 1);
            st.z0(91, 0);
        }
    }

    public boolean n3() {
        return Settings.System.getInt(App.c().getContentResolver(), "gps_auto_time", 0) == 1;
    }

    public final boolean o3(int[] iArr, int i2) {
        return iArr != null && iArr.length >= i2;
    }

    @Override // o1.r
    public void z1(byte[] bArr, int i2, int i3) {
        U2(bArr, i2, i3);
    }
}
