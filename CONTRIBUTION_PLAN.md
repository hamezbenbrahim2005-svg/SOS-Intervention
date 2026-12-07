# SOS Intervention — team branch plan

All three branches must start from the same converted Java baseline on `main`. Each branch contains the **entire Android Studio project**; a person edits only the files assigned to that branch and pushes to the same GitHub repository.

## Branch ownership

| Responsible | Branch | Owns | Main responsibility |
|---|---|---|---|
| Me | `feature/main-screen` | `MainActivity.java`, `res/layout/activity_main.xml` | Main screen, loading the expert list, availability checkbox/filter, selecting an expert, and opening the details screen. |
| P1 | `feature/expert-list` | `Expert.java`, `ExpertData.java`, `ExpertAdapter.java`, `res/layout/item_expert.xml` | Expert model/data and how each expert appears in the list. Keep the agreed model API stable. |
| P2 | `feature/expert-details` | `DetailActivity.java`, `res/layout/activity_detail.xml` | Expert detail display and the call, map, and quote-request email actions. |

`ExpertIntentContract.java` is shared infrastructure. It is already included in the baseline and must not be independently rewritten on any feature branch. The Android manifest, Gradle files, package name, and shared resource names should also remain unchanged unless the team agrees first.

## Interfaces that must stay stable

### Expert model (P1 owns its implementation)

Keep this constructor and these methods so the other branches continue to compile:

- `new Expert(String nom, String specialite, double tarifHoraire, String telephone, String email, double latitude, double longitude, boolean estDisponible, int iconeResId)`
- `getNom()`, `getSpecialite()`, `getTarifHoraire()`, `getTelephone()`, `getEmail()`, `getLatitude()`, `getLongitude()`, `isEstDisponible()`, `getIconeResId()`
- `ExpertData.getExperts()` returns `ArrayList<Expert>`.
- `ExpertAdapter(Context, ArrayList<Expert>)` and `mettreAJour(List<Expert>)` remain available.

### Main screen → details screen (Me and P2)

`MainActivity` sends the expert details using the constants in `ExpertIntentContract.java`. `DetailActivity` reads the same constants. Do not change the extra names or value types without coordinating with the other person:

- `EXTRA_NOM` / `EXTRA_SPECIALITE` / `EXTRA_TELEPHONE` / `EXTRA_EMAIL`: `String`
- `EXTRA_TARIF` / `EXTRA_LATITUDE` / `EXTRA_LONGITUDE`: `double`
- `EXTRA_DISPONIBLE`: `boolean`
- `EXTRA_ICONE` / `EXTRA_POSITION` / `EXTRA_TOTAL`: `int`

## GitHub setup

One person creates the GitHub repository and pushes this converted project to `main` first. Then each person creates their own branch from that same `main` commit. Do not create three separate repositories.

```bash
# The repository owner: from the project folder
git init
git add .
git commit -m "Convert Android app from Kotlin to Java"
git branch -M main
git remote add origin <GITHUB_REPOSITORY_URL>
git push -u origin main
```

Each teammate clones the same repository, then creates and pushes their assigned branch:

```bash
git clone <GITHUB_REPOSITORY_URL>
 cd SOSIntervention-main
git switch -c feature/main-screen       # Me
 # OR: git switch -c feature/expert-list  # P1
 # OR: git switch -c feature/expert-details # P2

 # Edit only your assigned files, then:
git add <your-assigned-files>
git commit -m "Implement <your-part>"
git push -u origin <your-branch-name>
```

Replace the sample `git add` path with the files you actually changed. Each branch is a full copy of the project because it was created from `main`; do not copy only your own files into an empty branch.

## Integration rules

1. Make the initial Java baseline commit to `main` before anyone starts feature work.
2. Everyone works on their own branch and pushes independently.
3. Open a Pull Request from each feature branch into `main` when that part is ready.
4. Review and merge one PR at a time. Since the ownership areas are separate, ordinary work should not overlap.
5. Before merging, the owner must build and run the app. After all PRs are merged, build and test the integrated `main` branch again.
6. If a change needs a file owned by another person, agree on the interface first rather than silently editing the other person's files.

## Baseline behavior to preserve

- The main screen displays all 12 experts.
- The checkbox filters the list to available experts.
- Tapping a row opens the selected expert's detail screen and passes the correct details and displayed position/count.
- The detail screen displays availability and offers dial, map, and email intents.
- The adapter highlights unavailable experts whose hourly rate is greater than 50 DT/h.
