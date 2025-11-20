# Split Bill Backend API

FastAPI backend service for the Split Bill Android app.

## Setup

1. **Install dependencies**
   ```bash
   python -m venv venv
   source venv/bin/activate  # On Windows: venv\Scripts\activate
   pip install -r requirements.txt
   ```

2. **Configure environment**
   ```bash
   cp .env.example .env
   # Edit .env with your credentials
   ```

3. **Set up MongoDB Atlas**
   - Create account at https://www.mongodb.com/cloud/atlas
   - Create a cluster
   - Get connection string
   - Add to `.env` as `MONGODB_URL`

4. **Set up Google Vision API**
   - Create GCP project
   - Enable Vision API
   - Create service account key
   - Download JSON and set path in `.env`

5. **Run the server**
   ```bash
   uvicorn main:app --reload
   ```

## API Endpoints

### Authentication
- `POST /auth` - Create or authenticate user
- `GET /auth/me` - Get current user info

### Receipt Processing
- `POST /upload-receipt` - Upload receipt image for OCR processing

### Split Management
- `POST /create-split` - Create a new expense split

### Group Management
- `POST /group` - Create a new group
- `GET /group/{group_id}` - Get group details
- `POST /group/{group_id}/join` - Join a group
- `GET /group` - List user's groups

### History
- `GET /history` - Get expense history (user or group)

## API Documentation

Once the server is running, visit:
- Swagger UI: http://localhost:8000/docs
- ReDoc: http://localhost:8000/redoc

## Deployment

### Render
1. Connect GitHub repo
2. Set build command: `pip install -r requirements.txt`
3. Set start command: `uvicorn main:app --host 0.0.0.0 --port $PORT`
4. Add environment variables

### Heroku
```bash
heroku create split-bill-api
heroku config:set MONGODB_URL=your_url
heroku config:set GOOGLE_APPLICATION_CREDENTIALS=your_path
git push heroku main
```

## Database Schema

See `models.py` for data models:
- Users
- Receipts
- Expenses
- Groups

## Testing

```bash
pytest
```


