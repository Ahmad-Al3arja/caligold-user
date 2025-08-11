# Admin Features Management Guide

## Overview
The admin can now manage "Why Choose Us" features through the backend API, including uploading and selecting custom images for each feature.

## File Storage Setup
- Images are stored in `./storage/images/` folder in the backend
- Supported formats: JPG, JPEG, PNG, GIF, WEBP
- Maximum file size: 10MB
- Files are automatically renamed with UUID to prevent conflicts

## API Endpoints

### 1. File Upload
```
POST /api/admin/files/upload
Content-Type: multipart/form-data

Parameters:
- file: The image file to upload

Response:
{
  "success": true,
  "message": "File uploaded successfully",
  "data": {
    "filePath": "/images/uuid-filename.jpg",
    "fileName": "original-filename.jpg",
    "fileSize": "123456"
  }
}
```

### 2. Feature Management

#### Get All Features
```
GET /api/admin/features
Authorization: Bearer <admin-token>
```

#### Create New Feature
```
POST /api/admin/features
Content-Type: multipart/form-data
Authorization: Bearer <admin-token>

Parameters:
- title: Feature title
- description: Feature description
- icon: Emoji icon (e.g., "🐾", "👥", "💳")
- displayOrder: Display order (1, 2, 3, etc.)
- image: (optional) Image file
```

#### Update Feature
```
PUT /api/admin/features/{id}
Content-Type: multipart/form-data
Authorization: Bearer <admin-token>

Parameters:
- title: Feature title
- description: Feature description
- icon: Emoji icon
- displayOrder: Display order
- image: (optional) New image file (replaces existing)
```

#### Delete Feature
```
DELETE /api/admin/features/{id}
Authorization: Bearer <admin-token>
```

#### Toggle Feature Active Status
```
PATCH /api/admin/features/{id}/toggle-active
Authorization: Bearer <admin-token>
```

### 3. File Management

#### Check if File Exists
```
GET /api/admin/files/check/{fileName}
Authorization: Bearer <admin-token>
```

#### Delete File
```
DELETE /api/admin/files/{fileName}
Authorization: Bearer <admin-token>
```

## Image Serving
- Images are served from: `http://localhost:8080/api/images/{filename}`
- Frontend automatically constructs full URLs for database image paths

## Admin Workflow

### 1. Upload Images
1. Use the file upload endpoint to upload images
2. Note the returned `filePath` (e.g., `/images/uuid-filename.jpg`)

### 2. Create/Update Features
1. Use the feature management endpoints
2. Set the `image` parameter to the uploaded file
3. Or manually set `imageUrl` to the file path from step 1

### 3. Manage Content
- Features are automatically displayed on the frontend
- Only active features are shown to users
- Features are ordered by `displayOrder`

## Example Usage

### Upload an Image
```bash
curl -X POST http://localhost:8080/api/admin/files/upload \
  -H "Authorization: Bearer YOUR_ADMIN_TOKEN" \
  -F "file=@pet-friendly.jpg"
```

### Create a Feature with Image
```bash
curl -X POST http://localhost:8080/api/admin/features \
  -H "Authorization: Bearer YOUR_ADMIN_TOKEN" \
  -F "title=Pet Friendly Service" \
  -F "description=Bring your pets along at no extra cost" \
  -F "icon=🐾" \
  -F "displayOrder=1" \
  -F "image=@pet-friendly.jpg"
```

## Database Schema
```sql
CREATE TABLE features (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    icon VARCHAR(50) NOT NULL,
    image_url VARCHAR(500),
    display_order INT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at DATETIME,
    updated_at DATETIME
);
```

## Security Notes
- Only admin users can access these endpoints
- File uploads are validated for type and size
- Old images are automatically deleted when replaced
- All operations are logged for audit purposes 