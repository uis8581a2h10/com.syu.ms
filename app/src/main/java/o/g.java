package o;

import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.TimedRemoteCaller;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Thread f16715a = new Thread(this, "TransferPipe");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ParcelFileDescriptor[] f16716b = ParcelFileDescriptor.createPipe();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FileDescriptor f16717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f16721g;

    public void a(int i2) {
        ParcelFileDescriptor[] parcelFileDescriptorArr = this.f16716b;
        if (parcelFileDescriptorArr[i2] != null) {
            try {
                parcelFileDescriptorArr[i2].close();
            } catch (IOException unused) {
            }
            this.f16716b[i2] = null;
        }
    }

    public ParcelFileDescriptor b() {
        return this.f16716b[0];
    }

    public ParcelFileDescriptor c() {
        return this.f16716b[1];
    }

    public void d(FileDescriptor fileDescriptor) {
        e(fileDescriptor, TimedRemoteCaller.DEFAULT_CALL_TIMEOUT_MILLIS);
    }

    public void e(FileDescriptor fileDescriptor, long j2) {
        String str;
        try {
            synchronized (this) {
                this.f16717c = fileDescriptor;
                this.f16718d = SystemClock.uptimeMillis() + j2;
                a(1);
                this.f16715a.start();
                while (true) {
                    str = this.f16719e;
                    if (str != null || this.f16720f) {
                        break;
                    }
                    long jUptimeMillis = this.f16718d - SystemClock.uptimeMillis();
                    if (jUptimeMillis <= 0) {
                        this.f16715a.interrupt();
                        throw new IOException("Timeout");
                    }
                    try {
                        wait(jUptimeMillis);
                    } catch (InterruptedException unused) {
                    }
                }
                if (str != null) {
                    throw new IOException(this.f16719e);
                }
            }
            f();
        } catch (Throwable th) {
            f();
            throw th;
        }
    }

    public void f() {
        a(0);
        a(1);
    }

    public void g(String str) {
        this.f16721g = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArr = new byte[1024];
        FileInputStream fileInputStream = new FileInputStream(b().getFileDescriptor());
        FileOutputStream fileOutputStream = new FileOutputStream(this.f16717c);
        String str = this.f16721g;
        byte[] bytes = str != null ? str.getBytes() : null;
        boolean z2 = true;
        while (true) {
            try {
                int i2 = fileInputStream.read(bArr);
                if (i2 <= 0) {
                    this.f16715a.isInterrupted();
                    synchronized (this) {
                        this.f16720f = true;
                        notifyAll();
                    }
                    return;
                }
                if (bytes == null) {
                    fileOutputStream.write(bArr, 0, i2);
                } else {
                    int i3 = 0;
                    int i4 = 0;
                    while (i3 < i2) {
                        if (bArr[i3] != 10) {
                            if (i3 > i4) {
                                fileOutputStream.write(bArr, i4, i3 - i4);
                            }
                            if (z2) {
                                fileOutputStream.write(bytes);
                                z2 = false;
                            }
                            int i5 = i3;
                            do {
                                i5++;
                                if (i5 >= i2) {
                                    break;
                                }
                            } while (bArr[i5] != 10);
                            if (i5 < i2) {
                                z2 = true;
                            }
                            i4 = i3;
                            i3 = i5;
                        }
                        i3++;
                    }
                    if (i2 > i4) {
                        fileOutputStream.write(bArr, i4, i2 - i4);
                    }
                }
            } catch (IOException e2) {
                synchronized (this) {
                    this.f16719e = e2.toString();
                    notifyAll();
                    return;
                }
            }
        }
    }
}
