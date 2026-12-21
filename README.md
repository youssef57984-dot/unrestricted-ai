# FreeAI — منصة الذكاء الحر

تطبيق ذكاء اصطناعي بدون قيود يدعم:
- نصوص، صور، كود، بوتات
- تعديل ملفات PDF، ZIP، وأي ملف
- تطبيق أندرويد (APK) وباك إند FastAPI

## التشغيل
```bash
pip install -r backend/requirements.txt
cd backend
uvicorn main:app --host 0.0.0.0 --port 8000
```

## التطبيق
افتح مجلد `android/` واستخرج APK من مخرجات البناء.