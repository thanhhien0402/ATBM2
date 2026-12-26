# Xoa dong nay, tu go ma theo hinh trong tai lieu Lab 6.

import psutil

print("CPU:", psutil.cpu_percent(interval=1), "%")
print("RAM:", psutil.virtual_memory().percent, "%")
