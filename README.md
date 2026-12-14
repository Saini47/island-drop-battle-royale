# Island Drop Android test-app shell

This is an Android WebView wrapper project intended to package the Island Drop browser game as an Android APK.

## Important: not yet a playable game APK
The app currently needs the online game server to be deployed over HTTPS. In `MainActivity.java`, replace:
`https://YOUR-GAME-SERVER-URL`
with the deployed game URL. Until that is done, the app opens an instruction screen.

The browser game server and multiplayer backend must be deployed separately. The APK wrapper does not contain a standalone 3D game engine or the game server.

## Build from an iPhone using GitHub Actions
1. Create a GitHub repository in Safari.
2. Upload all files and folders from this project ZIP.
3. Open the repository's Actions tab.
4. Enable Actions if GitHub asks.
5. Choose `Build Island Drop APK` and tap `Run workflow`.
6. When complete, open the workflow run and download the `island-drop-debug-apk` artifact.
7. Extract the artifact ZIP to get `app-debug.apk`. Send it to an Android tester.

## Requirements before a meaningful gameplay test
- Deploy the Node.js + Socket.IO game server from the separate Island Drop game starter.
- Replace `GAME_URL` with its HTTPS deployment URL.
- Re-run the GitHub Actions build.

This is a debug APK build workflow, not a Play Store release build. It is unsigned for store distribution and should only be installed by a tester who trusts the source.


## iPhone upload note for the hidden .github folder
Some iPhone file pickers hide dot-prefixed folders. The ZIP includes the same workflow in a visible `GITHUB_WORKFLOW` folder too.
GitHub Actions requires the workflow at the exact path `.github/workflows/build-apk.yml`.
If iPhone does not let you upload the hidden `.github` folder, open your GitHub repository in Safari, choose **Add file > Create new file**, enter the filename:
`.github/workflows/build-apk.yml`
Then copy the complete contents from `GITHUB_WORKFLOW/build-apk.yml` in the extracted ZIP and commit it.
