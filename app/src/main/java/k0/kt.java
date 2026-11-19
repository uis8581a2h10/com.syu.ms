package k0;

import android.content.IntentFilter;
import android.media.MediaPlayer;
import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.os.RemoteException;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.text.format.Time;
import android.util.Log;
import android.view.WindowManager;
import app.App;
import com.syu.ms.R;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class kt extends nt implements o1.r {
    public static boolean P = false;
    public static boolean Q = false;
    public int A;
    public Runnable B;
    public Runnable C;
    public ut D;
    public int E;
    public int F;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public Runnable K;
    public long L;
    public int M;
    public int N;
    public int O;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f7385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f7386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f7387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f7388g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f7389h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f7390i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f7391j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte f7392k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte f7393l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7394m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7395n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7396o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7397p;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public MediaPlayer f7404w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f7405x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f7406y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f7407z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o1.g0 f7383b = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7384c = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int[] f7398q = {2, 3, 4, 5, 1, 6, 7};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7399r = 7;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte f7400s = DhcpPacket.DHCP_DOMAIN_NAME;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7401t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f7402u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7403v = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kt.this.f7405x = false;
            u0.d.x0(0);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kt ktVar = kt.this;
            z.k.s(227, 50, ktVar.f7407z, ktVar.A);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaPlayer mediaPlayer = kt.this.f7404w;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                kt.this.f7404w.reset();
                kt.this.f7404w.release();
                kt.this.f7404w = null;
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Settings.System.putInt(App.c().getContentResolver(), "gps_auto_time", 1);
            Settings.Global.putInt(App.c().getContentResolver(), "auto_time", 1);
            Settings.Global.putInt(App.c().getContentResolver(), "auto_time_zone", 1);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kt ktVar = kt.this;
            if (ktVar.F == 1) {
                ktVar.F = 0;
            } else {
                ktVar.F = 1;
            }
            u0.d.x0(ktVar.F);
            a.f.p().w(" F005 runTest  handbrake n " + kt.this.F);
            o1.m.a().postDelayed(kt.this.I, 10000L);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            st.z0(122, kt.this.f7383b.b(8, 0));
            if (!kt.P) {
                st.z0(104, kt.this.f7383b.b(1, 0));
                st.z0(103, kt.this.f7383b.b(5, 0));
                st.z0(99, kt.this.f7383b.b(2, 0));
                st.z0(120, kt.this.f7383b.b(7, 0));
                z.k.s(227, 44, kt.this.f7383b.b(3, 0));
                z.k.s(227, 43, kt.this.f7383b.b(1, 0));
                z.k.s(227, 42, kt.this.f7383b.b(5, 0));
                return;
            }
            kt.this.f7383b.e(1, 1);
            z.k.s(227, 43, 1);
            st.z0(104, 1);
            kt.this.f7383b.e(5, 1);
            z.k.s(227, 42, 1);
            st.z0(103, 1);
            st.z0(99, 1);
            kt.this.f7383b.e(2, 1);
            st.z0(120, 0);
            kt.this.f7383b.e(7, 0);
            boolean unused = kt.P = false;
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Time f7414a = new Time();

        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            this.f7414a = time;
            time.setToNow();
            long millis = this.f7414a.toMillis(false) / DateUtils.MINUTE_IN_MILLIS;
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (kt.this.L == millis && kt.this.M == zIs24HourFormat) {
                return;
            }
            kt.this.L = millis;
            kt.this.M = zIs24HourFormat ? 1 : 0;
            Time time2 = this.f7414a;
            z.k.s(227, 36, (byte) time2.hour, (byte) time2.minute, (byte) time2.second);
        }
    }

    public kt() {
        ot otVar = this.f8513a;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 1;
        otVar.f8836m = new int[]{33, 34, 36, 37, 38, 39, 41, 42, 55, 57, 58};
        this.f7405x = false;
        this.f7406y = new a();
        this.B = new b();
        this.C = new c();
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = new e();
        this.J = new f();
        this.K = new g();
        this.L = -1L;
        this.M = -1;
        this.N = 0;
        this.O = 0;
    }

    public static Process i3() {
        File file = new File("/system/xbin/ru");
        return file.exists() ? Runtime.getRuntime().exec(file.getAbsolutePath()) : Runtime.getRuntime().exec("su");
    }

    public static Process j3(String str) throws Throwable {
        Process processI3 = i3();
        DataOutputStream dataOutputStream = null;
        try {
            DataOutputStream dataOutputStream2 = new DataOutputStream(processI3.getOutputStream());
            try {
                dataOutputStream2.writeBytes(str + "\n");
                dataOutputStream2.writeBytes("exit $?\n");
                try {
                    dataOutputStream2.close();
                } catch (IOException unused) {
                }
                return processI3;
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

    public static void m3() throws InterruptedException {
        j3("chmod 666 /dev/alarm").waitFor();
    }

    public static void o3(int i2, int i3) throws InterruptedException, IOException {
        m3();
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

    /* JADX WARN: Code duplicated, block: B:64:0x00e7  */
    @Override // k0.nt
    public void O2(int[] iArr) {
        super.O2(iArr);
        if (iArr == null || iArr.length < 2) {
            return;
        }
        int i2 = 0;
        int i3 = iArr[0];
        int i4 = iArr[0];
        int i5 = iArr[1];
        if (i4 == 33) {
            this.N = pt.f9203g[23];
            if (i5 == 1) {
                h3(12, 1);
                return;
            }
            h3(12, 0);
        }
        if (i4 == 34) {
            this.N = pt.f9203g[11];
            if (i5 == 1) {
                h3(3, 1);
                return;
            } else {
                h3(3, 0);
                return;
            }
        }
        if (i4 == 41) {
            this.N = pt.f9203g[19] - 36;
            Log.d("voll", " MainServer F005 VA_CMD_AIR_TEMP_LEFT codeValue = " + i5 + " value = " + this.N);
            if (i5 == 1) {
                int i6 = this.N;
                if (i6 < 29) {
                    int i7 = i6 + 1;
                    this.N = i7;
                    h3(8, i7);
                    return;
                }
                return;
            }
            int i8 = this.N;
            if (i8 >= 0) {
                int i9 = i8 - 1;
                this.N = i9;
                h3(9, i9);
                return;
            }
            return;
        }
        if (i4 == 42) {
            int i10 = pt.f9203g[19] - 36;
            this.N = i10;
            if (i5 == 1) {
                if (i10 < 29) {
                    int i11 = i10 + 1;
                    this.N = i11;
                    h3(8, i11);
                    return;
                }
                return;
            }
            if (i10 > 0) {
                int i12 = i10 - 1;
                this.N = i12;
                h3(9, i12);
                return;
            }
            return;
        }
        if (i4 == 55) {
            int i13 = iArr[1];
            int i14 = pt.f9203g[19] - 36;
            this.N = i14;
            if (i13 < 1000) {
                if (i13 >= 18 && i13 <= 32) {
                    i2 = (i13 * 2) - 36;
                } else if (i13 > 32) {
                    i2 = 28;
                }
            } else if (i13 > 2000) {
                i2 = i14 + ((i13 - 2000) * 2);
                if (i2 > 28) {
                    i2 = 28;
                }
            } else {
                int i15 = i14 - ((i13 - 1000) * 2);
                if (i15 >= 0) {
                    i2 = i15;
                }
            }
            h3(8, i2);
            return;
        }
        if (i4 == 57) {
            this.N = pt.f9203g[22];
            if (i5 == 1) {
                h3(4, 1);
                return;
            } else {
                h3(4, 0);
                return;
            }
        }
        if (i4 == 58) {
            int i16 = iArr[1] & 255;
            if (i16 <= 7) {
                h3(6, i16);
                return;
            }
            return;
        }
        switch (i4) {
            case 36:
                this.N = pt.f9203g[20];
                if (i5 != 1) {
                    h3(0, 0);
                } else {
                    h3(0, 1);
                }
                break;
            case 37:
                this.N = pt.f9203g[13];
                if (i5 != 1) {
                    h3(2, 0);
                } else {
                    h3(2, 1);
                }
                break;
            case 38:
                this.N = pt.f9203g[12];
                if (i5 != 1) {
                    h3(1, 0);
                } else {
                    h3(1, 1);
                }
                break;
            case 39:
                int i17 = pt.f9203g[18];
                this.N = i17;
                if (i5 == -2) {
                    if (i17 > 0) {
                        this.N = i17 - 1;
                    }
                    h3(7, this.N);
                } else if (i5 == -1) {
                    if (i17 < 7) {
                        this.N = i17 + 1;
                    }
                    h3(6, this.N);
                }
                break;
        }
    }

    @Override // k0.nt
    public void S2() {
        st.A(this.K);
        z.k.s(227, 39, 16);
        z.k.s(227, 39, 23);
        z.k.s(227, 39, 25);
        o1.l.a().postDelayed(new d(), 30000L);
        z.k.s(227, 40, 0);
        st.z0(61, 0);
        u0.b.b4 = true;
        u0.b.f17366y0 = 1;
        u0.b.f17368z0 = 0;
        u0.b.A0 = 768;
        u0.b.B0 = 257;
        u0.b.C0 = 451;
        this.f7401t = a.i.k("ro.fyt.car_type", WindowManager.LayoutParams.TYPE_HIDDEN_NAV_CONSUMER);
        this.f7402u = a.i.k("ro.fyt.country", 0);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("net.easyconn.android.mirror.in");
        intentFilter.addAction("net.easyconn.android.mirror.out");
        intentFilter.addAction("net.easyconn.iphone.inner.mirror.in");
        intentFilter.addAction("net.easyconn.iphone.inner.mirror.out");
        intentFilter.addAction("net.easyconn.iphone.mirror.in");
        intentFilter.addAction("net.easyconn.iphone.mirror.out");
        this.D = new ut();
        App.c().registerReceiver(this.D, intentFilter);
        Time time = new Time(Time.getCurrentTimezone());
        time.setToNow();
        z.k.s(227, 36, (byte) time.hour, (byte) time.minute, (byte) time.second);
        this.f7383b.a();
        z.k.s(227, 44, this.f7383b.b(3, 0));
        st.z0(107, this.f7383b.b(3, 0));
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        byte b2;
        byte b3 = bArr[i2];
        if (b3 == -86) {
            Log.d("auto", "car foo5 0xaa auto test");
            int i5 = i2 + 1;
            rt.o(bArr, i5, bArr[i5]);
        }
        if (b3 == 65) {
            byte b4 = bArr[i2 + 1];
            this.f7385d = b4;
            this.f7386e = bArr[i2 + 2];
            this.f7387f = bArr[i2 + 3];
            this.f7388g = bArr[i2 + 4];
            this.f7389h = bArr[i2 + 5];
            this.f7390i = bArr[i2 + 6];
            st.z0(128, b4 & 255);
            st.z0(129, this.f7386e & 255);
            st.z0(130, this.f7387f & 255);
            st.z0(132, this.f7388g & 255);
            st.z0(133, this.f7389h & 255);
            int i6 = this.f7387f & 255;
            if (((i6 > 0 && i6 < 47) || (i6 > 51 && i6 <= 59)) && !Q) {
                Q = true;
                u0.b.B0 = 436;
                u0.b.C0 = 385;
                st.A0(131, new int[]{1}, ProxyProperties.LOCAL_EXCL_LIST);
            } else if ((i6 == 0 || (i6 >= 47 && i6 <= 51)) && Q) {
                Q = false;
                u0.b.B0 = 257;
                u0.b.C0 = 451;
                st.A0(131, new int[]{0}, ProxyProperties.LOCAL_EXCL_LIST);
                g.a.f2217j = -1;
                u0.c.f17374f.c();
            }
            byte b5 = this.f7390i;
            if ((b5 & 255) == 1 || (b5 & 255) == 2) {
                try {
                    if (this.f7404w == null) {
                        y0.j.a3().Z0(22, new int[]{1}, null, null);
                        if (this.f7404w == null) {
                            this.f7404w = new MediaPlayer();
                        }
                        if ((this.f7390i & 255) == 2) {
                            this.f7404w = MediaPlayer.create(App.c(), R.raw.bjy);
                        } else {
                            this.f7404w = MediaPlayer.create(App.c(), R.raw.tsy);
                        }
                        this.f7404w.start();
                        o1.m.a().removeCallbacks(this.C);
                        o1.m.a().postDelayed(this.C, 3000L);
                        return;
                    }
                    return;
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            return;
        }
        if (b3 == 112) {
            byte b6 = bArr[i2 + 2];
            this.f7386e = b6;
            byte b7 = bArr[i2 + 3];
            this.f7387f = b7;
            i4 = (b6 & 255) != 5 ? b7 & 255 : 5;
            a.f.p().w(" F005 0x70  EPB B1 = " + (this.f7386e & 255) + " B2 = " + ((int) this.f7387f) + " epb = " + i4);
            st.z0(137, i4);
            return;
        }
        if (b3 == 113) {
            this.f7385d = bArr[i2 + 1];
            this.f7386e = bArr[i2 + 2];
            this.f7387f = bArr[i2 + 3];
            this.f7388g = bArr[i2 + 4];
            a.f.p().w(" F005 0x71  ESC = " + (this.f7388g & 255));
            if (this.f7402u != 0) {
                st.z0(117, this.f7385d & 255);
                st.z0(111, this.f7388g & 255);
            }
            st.z0(135, this.f7386e & 255);
            st.z0(136, this.f7387f & 255);
            return;
        }
        switch (b3) {
            case 15:
                a.f.p().x(" *** new 0x0f ** ", bArr, i2, i3);
                byte b8 = bArr[i2 + 1];
                this.f7385d = b8;
                n3(b8 & 3);
                break;
            case 16:
                byte b9 = bArr[i2 + 1];
                this.f7385d = b9;
                this.f7386e = bArr[i2 + 2];
                this.f7387f = bArr[i2 + 3];
                this.f7388g = bArr[i2 + 4];
                this.f7389h = bArr[i2 + 5];
                this.f7390i = bArr[i2 + 6];
                this.f7391j = bArr[i2 + 7];
                this.f7392k = bArr[i2 + 8];
                st.z0(85, b9 & 31);
                st.z0(30, this.f7386e & 1);
                st.z0(31, (this.f7386e >> 1) & 1);
                st.z0(32, (this.f7386e >> 2) & 1);
                st.z0(33, (this.f7386e >> 3) & 1);
                st.z0(34, (this.f7386e >> 4) & 1);
                st.z0(35, (this.f7386e >> 5) & 1);
                st.z0(36, (this.f7386e >> 6) & 1);
                st.z0(59, (this.f7386e >> 7) & 1);
                int i7 = (int) (((double) (((this.f7387f << 8) & 65280) | (this.f7388g & 255))) * 0.0625d);
                i4 = this.f7402u != 1 ? 15 : 5;
                if (i7 >= i4) {
                    if (!this.f7405x && u0.b.f17330k == 1) {
                        this.f7405x = true;
                        o1.m.a().postDelayed(this.f7406y, 10000L);
                    }
                } else if (i7 < i4) {
                    this.f7405x = false;
                    a.f.p().w(" -- F005 -- 22  onHandle  iSpeed = " + i7 + " DataMain.sHandbrake = " + u0.b.f17330k);
                    o1.m.a().removeCallbacks(this.f7406y);
                    if (u0.b.f17330k == 0) {
                        u0.d.x0(1);
                    }
                }
                int i8 = this.f7403v;
                if (i8 >= 30 && i7 > i8) {
                    try {
                        MediaPlayer mediaPlayer = this.f7404w;
                        if (mediaPlayer == null) {
                            if (mediaPlayer == null) {
                                this.f7404w = new MediaPlayer();
                            }
                            this.f7404w = MediaPlayer.create(App.c(), R.raw.bjy);
                            a.f.p().w(" *** mSpeedAlarm mReleaseMedia bjy");
                            this.f7404w.start();
                            o1.m.a().removeCallbacks(this.C);
                            o1.m.a().postDelayed(this.C, 3000L);
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                st.z0(7, ((this.f7387f << 8) & 65280) | (this.f7388g & 255));
                st.z0(37, ((this.f7389h << 8) & 65280) | (this.f7390i & 255));
                st.z0(38, this.f7391j & 255);
                st.z0(86, this.f7392k & 1);
                break;
            case 17:
                byte b10 = bArr[i2 + 1];
                this.f7385d = b10;
                this.f7386e = bArr[i2 + 2];
                this.f7387f = bArr[i2 + 3];
                this.f7388g = bArr[i2 + 4];
                this.f7389h = bArr[i2 + 5];
                this.f7390i = bArr[i2 + 6];
                this.f7391j = bArr[i2 + 7];
                this.f7392k = bArr[i2 + 8];
                this.f7393l = bArr[i2 + 9];
                st.z0(39, b10 & 3);
                if (this.f7402u == 0) {
                    st.z0(111, this.f7386e & 3);
                    st.z0(117, this.f7392k & 1);
                }
                st.z0(101, this.f7387f & 1);
                st.z0(92, this.f7388g & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(93, this.f7389h & 255);
                st.z0(102, this.f7390i & 1);
                st.z0(116, this.f7391j & 1);
                break;
            case 18:
                st.z0(8, ((bArr[i2 + 5] & 255) | ((bArr[i2 + 4] << 8) & 65280)) >> (-11999));
                break;
            case 19:
                byte b11 = bArr[i2 + 1];
                this.f7385d = b11;
                st.z0(40, b11 & 1);
                st.z0(41, (this.f7385d >> 1) & 1);
                st.z0(60, (this.f7385d >> 2) & 1);
                break;
            case 20:
                byte b12 = bArr[i2 + 1];
                this.f7385d = b12;
                byte b13 = bArr[i2 + 2];
                this.f7386e = b13;
                this.f7387f = bArr[i2 + 3];
                this.f7388g = bArr[i2 + 4];
                this.f7389h = bArr[i2 + 5];
                this.f7390i = bArr[i2 + 6];
                this.f7391j = bArr[i2 + 7];
                this.f7392k = bArr[i2 + 8];
                st.z0(42, ((b12 << 8) & 65280) | (b13 & 255));
                st.z0(43, this.f7387f & 1);
                st.z0(44, (this.f7387f >> 1) & 1);
                st.z0(45, (this.f7387f >> 2) & 3);
                st.z0(46, (this.f7387f >> 4) & 3);
                st.z0(61, (this.f7387f >> 6) & 1);
                st.z0(47, ((this.f7388g << 8) & 65280) | (this.f7389h & 255));
                st.z0(48, ((this.f7390i << 8) & 65280) | (this.f7391j & 255));
                st.z0(87, this.f7392k & 3);
                st.z0(88, (this.f7392k >> 2) & 15);
                break;
            case 21:
                byte b14 = bArr[i2 + 1];
                this.f7385d = b14;
                byte b15 = bArr[i2 + 2];
                this.f7386e = b15;
                byte b16 = bArr[i2 + 3];
                this.f7387f = b16;
                this.f7388g = bArr[i2 + 4];
                this.f7389h = bArr[i2 + 5];
                this.f7390i = bArr[i2 + 6];
                this.f7391j = bArr[i2 + 7];
                int i9 = (b14 * 3600) + (b15 * DhcpPacket.DHCP_VENDOR_CLASS_ID) + b16;
                if (!l3()) {
                    st.z0(49, i9);
                }
                byte b17 = this.f7385d;
                if (b17 < 0 || b17 > 23 || (b2 = this.f7386e) < 0 || b2 > 59) {
                    this.f7384c = false;
                } else {
                    this.f7384c = true;
                }
                if (b17 == 0 && this.f7386e == 0) {
                    this.f7384c = false;
                }
                if (l3()) {
                    this.f7384c = false;
                }
                if (this.f7384c) {
                    this.f7384c = false;
                    try {
                        o3(this.f7385d, this.f7386e);
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    } catch (InterruptedException e5) {
                        e5.printStackTrace();
                    }
                }
                st.z0(50, this.f7388g);
                byte b18 = this.f7388g;
                if (b18 == 0) {
                    this.f7403v = 0;
                } else {
                    this.f7403v = (b18 * 5) + 25;
                }
                int[] iArr = new int[1];
                byte b19 = this.f7389h;
                if (b19 > 10) {
                    b19 = 10;
                }
                iArr[0] = b19;
                st.z0(51, iArr);
                st.z0(118, this.f7390i & 1);
                st.z0(119, this.f7391j & 255);
                break;
            case 22:
                byte b20 = bArr[i2 + 1];
                this.f7385d = b20;
                this.f7386e = bArr[i2 + 2];
                this.f7387f = bArr[i2 + 3];
                st.z0(52, b20 & 1);
                st.z0(53, (this.f7385d >> 1) & 1);
                st.z0(54, (this.f7385d >> 2) & 1);
                st.z0(94, this.f7387f & 3);
                break;
            case 23:
                byte b21 = bArr[i2 + 1];
                this.f7385d = b21;
                this.f7386e = bArr[i2 + 2];
                this.f7387f = bArr[i2 + 3];
                this.f7388g = bArr[i2 + 4];
                this.f7389h = bArr[i2 + 5];
                this.f7390i = bArr[i2 + 6];
                this.f7391j = bArr[i2 + 7];
                st.z0(11, b21 & 7);
                st.z0(20, (this.f7385d >> 3) & 1);
                st.z0(12, (this.f7385d >> 7) & 1);
                st.z0(23, (this.f7385d >> 4) & 1);
                st.z0(13, (this.f7386e >> 1) & 1);
                int i10 = (this.f7386e >> 2) & 7;
                this.f7394m = i10;
                if (i10 < 0) {
                    this.f7394m = 0;
                } else if (i10 > 7) {
                    this.f7394m = 7;
                }
                st.z0(18, this.f7394m);
                this.f7395n = 0;
                this.f7396o = 0;
                this.f7397p = 0;
                byte b22 = this.f7386e;
                int i11 = (b22 >> 5) & 7;
                if (i11 == 0) {
                    this.f7396o = 1;
                } else if (i11 == 1) {
                    this.f7396o = 1;
                    this.f7397p = 1;
                } else if (i11 == 2) {
                    this.f7397p = 1;
                } else if (i11 == 3) {
                    this.f7395n = 1;
                    this.f7397p = 1;
                }
                st.z0(17, (b22 >> 5) & 7);
                st.z0(14, this.f7395n);
                st.z0(15, this.f7396o);
                st.z0(16, this.f7397p);
                st.z0(19, this.f7387f + 36);
                st.z0(21, this.f7388g);
                st.z0(22, this.f7389h & 1);
                st.z0(105, this.f7391j & 1);
                break;
            case 24:
                byte b23 = bArr[i2 + 1];
                this.f7385d = b23;
                this.f7386e = bArr[i2 + 2];
                this.f7387f = bArr[i2 + 3];
                this.f7388g = bArr[i2 + 4];
                this.f7389h = bArr[i2 + 5];
                this.f7390i = bArr[i2 + 6];
                this.f7391j = bArr[i2 + 7];
                this.f7392k = bArr[i2 + 8];
                if (pt.W == 0) {
                    st.z0(1, (b23 >> 7) & 1);
                    st.z0(2, this.f7386e & 1);
                } else {
                    st.z0(2, (b23 >> 7) & 1);
                    st.z0(1, this.f7386e & 1);
                }
                st.z0(4, (this.f7386e >> 1) & 1);
                st.z0(3, (this.f7386e >> 2) & 1);
                st.z0(5, (this.f7386e >> 3) & 1);
                st.z0(0, (this.f7386e >> 6) & 1);
                st.z0(55, (this.f7386e >> 7) & 1);
                st.z0(56, this.f7387f & 1);
                st.z0(89, this.f7388g & 3);
                st.z0(95, this.f7389h & 1);
                st.z0(96, this.f7390i & 3);
                st.z0(97, this.f7391j & 1);
                st.z0(106, this.f7392k & 1);
                break;
            case 25:
                byte b24 = bArr[i2 + 1];
                this.f7385d = b24;
                this.f7386e = bArr[i2 + 2];
                int i12 = b24 & DhcpPacket.DHCP_DOMAIN_NAME;
                this.f7399r = i12;
                if (i12 > 7) {
                    this.f7399r = 7;
                }
                st.z0(57, this.f7398q[this.f7399r]);
                st.z0(58, this.f7386e & 1);
                break;
            case 26:
                byte b25 = bArr[i2 + 1];
                this.f7385d = b25;
                this.f7386e = bArr[i2 + 2];
                this.f7387f = bArr[i2 + 3];
                this.f7388g = bArr[i2 + 4];
                this.f7389h = bArr[i2 + 5];
                st.z0(123, b25 & 255);
                st.z0(124, this.f7386e & 255);
                st.z0(125, this.f7387f & 255);
                st.z0(126, this.f7388g & 255);
                st.z0(127, this.f7389h & 255);
                break;
            case 27:
                if (!Q) {
                    byte b26 = bArr[i2 + 1];
                    this.f7385d = b26;
                    this.f7386e = bArr[i2 + 2];
                    st.z0(109, b26 & 127);
                    st.z0(110, this.f7386e & DhcpPacket.DHCP_DOMAIN_NAME);
                    break;
                }
                break;
            case 28:
                byte b27 = bArr[i2 + 1];
                this.f7385d = b27;
                byte b28 = bArr[i2 + 2];
                this.f7386e = b28;
                st.z0(113, ((b28 & 255) << 8) | (b27 & 255));
                break;
            case 29:
                int i13 = i2 + 1;
                if (this.f7400s != bArr[i13]) {
                    byte b29 = bArr[i13];
                    this.f7385d = b29;
                    this.f7400s = b29;
                    st.z0(115, b29 & 1);
                    if ((this.f7385d & 1) == 1) {
                        P = true;
                    }
                    o1.m.a().postDelayed(this.J, 500L);
                    break;
                }
                break;
            case 30:
                byte b30 = bArr[i2 + 1];
                this.f7385d = b30;
                if ((b30 & 1) != 1) {
                    st.z0(121, 0);
                } else {
                    st.z0(121, 1);
                    st.z0(121, 0);
                }
                break;
            case 31:
                byte b31 = bArr[i2 + 1];
                this.f7385d = b31;
                st.z0(134, b31 & 255);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f7383b.j();
        if (this.D != null) {
            App.c().unregisterReceiver(this.D);
        }
        st.r0(this.K);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 150) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        int i3;
        int i4 = 5;
        switch (i2) {
            case 1:
                if (k3(iArr, 1)) {
                    z.k.s(227, 32, iArr[0]);
                    Log.i("LLL", "C_CMD_BATTERY : 0xE3, 0x20, " + iArr[0]);
                }
                break;
            case 2:
                if (k3(iArr, 1)) {
                    int[] iArr2 = new int[3];
                    iArr2[0] = 227;
                    iArr2[1] = 35;
                    iArr2[2] = iArr[0] <= 0 ? 0 : 1;
                    z.k.s(iArr2);
                }
                break;
            case 3:
                if (k3(iArr, 1)) {
                    z.k.s(227, 37, iArr[0], 0);
                }
                break;
            case 4:
                if (k3(iArr, 1)) {
                    z.k.s(227, 38, iArr[0]);
                }
                break;
            case 5:
                if (k3(iArr, 1)) {
                    z.k.s(227, 39, iArr[0]);
                }
                break;
            case 6:
                if (k3(iArr, 1)) {
                    z.k.s(227, 40, iArr[0]);
                }
                break;
            case 8:
                if (k3(iArr, 1)) {
                    z.k.s(227, 41, iArr[0]);
                }
                break;
            case 9:
                if (iArr != null && iArr.length > 0) {
                    if (this.f7402u != 0) {
                        z.k.s(227, 69, 0, iArr[0]);
                        a.f.p().w(" F005 ESC writeMcu  0x45 , 0x00 , " + iArr[0]);
                    } else {
                        z.k.s(227, 45, iArr[0]);
                        a.f.p().w(" F005 ESC writeMcu  0x2D , " + iArr[0]);
                    }
                    Log.i("LLL", "C_CMD_DRIVE_NONSLIP : 0xE3, 0x2D, " + iArr[0]);
                    break;
                }
                break;
            case 10:
                if (iArr != null && iArr.length > 0) {
                    st.z0(99, iArr[0]);
                    this.f7383b.e(2, iArr[0]);
                    break;
                }
                break;
            case 11:
                if (iArr != null && iArr.length > 0) {
                    st.z0(103, iArr[0]);
                    this.f7383b.e(5, iArr[0]);
                    z.k.s(227, 42, iArr[0]);
                    Log.i("LLL", "C_CMD_AIR_AUTOClEAN : 0xE3, 0x2A, " + iArr[0]);
                    break;
                }
                break;
            case 12:
                if (iArr != null && iArr.length > 0) {
                    st.z0(104, iArr[0]);
                    this.f7383b.e(1, iArr[0]);
                    z.k.s(227, 43, iArr[0]);
                    Log.i("LLL", "C_CMD_INCAR_AUTOVENTILATION : 0xE3, 0x2B, " + iArr[0]);
                    break;
                }
                break;
            case 13:
                if (iArr != null && iArr.length > 0) {
                    st.z0(107, iArr[0]);
                    this.f7383b.e(3, iArr[0]);
                    z.k.s(227, 44, iArr[0]);
                    Log.i("LLL", "C_CMD_INCAR_AUTOLOCK : 0xE3, 0x2C, " + iArr[0]);
                    break;
                }
                break;
            case 15:
                if (k3(iArr, 2)) {
                    Log.i("LLL", "C_CMD_AIRSET : 0xE3, 0x40, " + iArr[0] + "," + iArr[1]);
                    z.k.s(227, 64, iArr[0], iArr[1]);
                }
                break;
            case 16:
                if (k3(iArr, 1)) {
                    Log.i("LLL", "C_CMD_AUTOHOLD : 0xE3, 0x31, " + iArr[0]);
                    z.k.s(227, 49, iArr[0]);
                }
                break;
            case 17:
                if (k3(iArr, 1)) {
                    Log.i("LLL", "C_CMD_HAC : 0xE3, 0x2E, " + iArr[0]);
                    if (this.f7402u == 0) {
                        z.k.s(227, 46, iArr[0]);
                    } else {
                        z.k.s(227, 69, 1, iArr[0]);
                    }
                }
                break;
            case 18:
                if (k3(iArr, 2)) {
                    Log.i("LLL", "C_CMD_HAC : 0xE3, 0x32, " + iArr[0] + " " + iArr[1]);
                    this.f7407z = iArr[0];
                    this.A = iArr[1];
                    o1.m.a().removeCallbacks(this.B);
                    o1.m.a().postDelayed(this.B, 500L);
                }
                break;
            case 19:
                if (iArr != null && iArr.length > 0) {
                    st.z0(120, iArr[0]);
                    this.f7383b.e(7, iArr[0]);
                    Log.i("QQQQ", "ints[0] :" + iArr[0]);
                    break;
                }
                break;
            case 20:
                if (k3(iArr, 1)) {
                    Log.i("LLL", "C_CARINFO_AUTO_PARK : 0xE3, 0x38, " + iArr[0] + ProxyProperties.LOCAL_EXCL_LIST + iArr[1]);
                    st.z0(122, iArr[1]);
                    this.f7383b.e(8, iArr[0]);
                    z.k.s(227, 56, iArr[0], iArr[1]);
                }
                break;
            case 21:
                if (k3(iArr, 1)) {
                    Log.i("driver", "C_CARINFO_SMART_DRIVER : 0xE3, 0x36, " + iArr[0] + " " + iArr[1]);
                    z.k.s(227, 54, iArr[0], iArr[1]);
                }
                break;
            case 22:
                if (k3(iArr, 1)) {
                    switch (iArr[0]) {
                        case 1:
                            i4 = 2;
                            i3 = 1;
                            break;
                        case 2:
                            i4 = 3;
                            i3 = 1;
                            break;
                        case 3:
                            i4 = 3;
                            i3 = 2;
                            break;
                        case 4:
                            i3 = 3;
                            i4 = i3;
                            break;
                        case 5:
                            i3 = 2;
                            i4 = 1;
                            break;
                        case 6:
                            i3 = 1;
                            i4 = i3;
                            break;
                        case 7:
                            i3 = 2;
                            i4 = 0;
                            break;
                        case 8:
                            i4 = 4;
                            i3 = 1;
                            break;
                        case 9:
                            i4 = 4;
                            i3 = 2;
                            break;
                        case 10:
                            i3 = 2;
                            break;
                        case 11:
                            i3 = 1;
                            break;
                        default:
                            i3 = 0;
                            i4 = i3;
                            break;
                    }
                    z.k.s(227, 66, i4, i3);
                }
                break;
            case 23:
                if (k3(iArr, 1)) {
                    Log.i("gdyy", "MS C_CARINFO_2020_DRIVERMODE : 0xE3, 0x43, " + iArr[0]);
                    z.k.s(227, 67, iArr[0]);
                }
                break;
            case 24:
                if (k3(iArr, 1)) {
                    Log.i("epb", "C_CMD_HDC : 0xE3, 0x45,0x02, " + iArr[0]);
                    z.k.s(227, 69, 2, iArr[0]);
                }
                break;
            case 25:
                if (k3(iArr, 1)) {
                    Log.i("epb", "C_CMD_AUTOHOLD_ENABLE : 0xE3, 0x45,0x03, " + iArr[0]);
                    z.k.s(227, 69, 3, iArr[0]);
                }
                break;
            case 26:
                if (k3(iArr, 1)) {
                    Log.i("epb", "C_CMD_EPB : 0xE3, 0x44, 0,1");
                    z.k.s(227, 68, 0, 1);
                }
                break;
        }
    }

    public final void h3(int i2, int i3) {
        z.k.s(227, 64, (byte) i2, (byte) i3);
        Log.d("voll", " MainServer F005 cmdAir 0x40 , " + i2 + " , " + i3);
    }

    public final boolean k3(int[] iArr, int i2) {
        return iArr != null && iArr.length >= i2;
    }

    public boolean l3() {
        return Settings.System.getInt(App.c().getContentResolver(), "gps_auto_time", 1) == 1;
    }

    public final void n3(int i2) {
        a.f.p().w(" *** setLanguage  lang=  " + i2 + " DataMain.sLanguage = " + u0.b.N3);
        Locale locale = Locale.SIMPLIFIED_CHINESE;
        if (i2 == 1 && u0.b.N3 != 4) {
            locale = Locale.ITALY;
        } else if (i2 == 2 && u0.b.N3 != 13) {
            locale = new Locale("pt", "BR");
        } else if (i2 == 0 && u0.b.N3 != 0) {
            locale = Locale.ENGLISH;
        }
        j.f.a(locale);
    }

    @Override // o1.r
    public void z1(byte[] bArr, int i2, int i3) {
        U2(bArr, i2, i3);
    }
}
