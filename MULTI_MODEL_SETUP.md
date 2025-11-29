# Multi-Model Agent Setup Guide

## Current Configuration

Your system is now configured for a **multi-model setup**:

- **Orchestrator Agent**: `gemini-1.5-flash` (requires tool support for delegation)
- **Other Agents**: `gemini-2.5-flash` (faster, cheaper, no tools needed)

## Getting Gemini 1.5 Access

### Option A: Check if you already have access

1. Go to https://aistudio.google.com/app/apikey
2. Click on your API key
3. Look at the "Available models" section
4. If you see `gemini-1.5-flash` or `gemini-1.5-pro`, you're good to go!

### Option B: Request access

1. Visit https://aistudio.google.com/
2. Sign in with your Google account
3. Navigate to API keys section
4. Look for an option to request access to Gemini 1.5 models
5. Fill out the request form

### Option C: Create a new project

Sometimes Gemini 1.5 access is tied to specific projects:

1. Go to https://console.cloud.google.com/
2. Create a new project
3. Enable the "Generative Language API"
4. Generate a new API key for this project
5. This new key might have Gemini 1.5 access

## Testing Your Access

Run this command to test if your API key has Gemini 1.5 access:

```bash
curl -H 'Content-Type: application/json' \
     -d '{"contents":[{"parts":[{"text":"Hello"}]}]}' \
     -X POST 'https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=YOUR_API_KEY'
```

If it works, you'll see a JSON response with "candidates". If it fails with 404, you don't have access yet.

## Once You Have Access

1. **Set your API key**:
   ```bash
   export GOOGLE_API_KEY=YOUR_NEW_KEY_WITH_GEMINI_1.5_ACCESS
   ```

2. **Start the server**:
   ```bash
   mvn clean compile exec:java -Dexec.mainClass=com.karthikeyan.businessworkflow.WorkflowWebServer
   ```

3. **Open the Web UI**:
   - Navigate to http://localhost:8080
   - Create a new session
   - Submit a requirement like "Build a simple calculator app"

## Benefits of Multi-Model Setup

- **Cost Optimization**: Gemini 2.5 is cheaper for simple agent tasks
- **Performance**: Gemini 2.5 is faster for straightforward responses
- **Functionality**: Gemini 1.5 provides tool support where needed (orchestrator)

## Troubleshooting

### Still getting "Tool use unsupported" error?

1. Verify your API key has Gemini 1.5 access using the curl command above
2. Make sure you restarted the server after setting the new API key
3. Check the server logs to confirm it's using `gemini-1.5-flash` for the orchestrator

### Want to use Gemini 1.5 for all agents?

Edit `AgentModelConfig.java` and change:
```java
private static final String DEFAULT_MODEL = "gemini-1.5-flash";
```

This will use Gemini 1.5 for all agents (more expensive but consistent).
