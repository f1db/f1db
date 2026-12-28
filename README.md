[![GitHub Release](https://img.shields.io/github/v/release/f1db/f1db?style=for-the-badge&labelColor=%23333&color=%23d40000&)](https://github.com/f1db/f1db/releases)
[![GitHub License](https://img.shields.io/github/license/f1db/f1db?style=for-the-badge&labelColor=%23333&color=%23d40000)](https://creativecommons.org/licenses/by/4.0/)
[![GitHub Downloads (all assets, all releases)](https://img.shields.io/github/downloads/f1db/f1db/total?style=for-the-badge&labelColor=%23333&color=%23d40000)](https://github.com/f1db/f1db/releases)
[![GitHub Repo stars](https://img.shields.io/github/stars/f1db/f1db?style=for-the-badge&labelColor=%23333&color=%23d40000)](https://github.com/f1db/f1db/stargazers)


## F1DB

[F1DB] is the most comprehensive free open source database with all-time Formula 1 racing data and statistics.

Whether you are building a custom website, mobile application or just using F1DB to query data, here is what we provide:

- All drivers
- All constructors (including chassis)
- All engine manufacturers (including engines)
- All tyre manufacturers
- All circuits (including layouts and SVG assets)
- All seasons from 1950 to present; including:
  - entrants
  - standings
- All races; including:
  - free practice and warming-up results
  - qualifying and pre-qualifying results
  - sprint race results
  - starting grid positions
  - race results
  - fastest laps
  - leading laps
  - pit stops
  - driver of the day results
  - standings

New releases will be available as soon as possible after every race. See also [Versioning](#versioning).

Release artifacts are available in the following formats:

- CSV
- JSON
- JSON splitted (multiple data files)
- SQL (MySQL, PostgreSQL or SQLite .sql dump files to create and populate a custom database)
- SQL with single inserts (much smaller .sql dump files with single insert per table; better performance but not supported by all platforms)
- SQLite database


## Notable changes in `>= v2027.0.0-beta1`

- Switched from `.zip` to npm-compatible `.tgz` release artifacts and removed Smile artifacts ([#167](https://github.com/f1db/f1db/discussions/167)). 
- Added `*_normalized` columns for case- and accent-insensitive filtering and sorting in the SQL and SQLite database artifacts ([#171](https://github.com/f1db/f1db/discussions/171)).
- Circuit Names ([#162](https://github.com/f1db/f1db/discussions/162))
  - Added `CircuitPreviousName` object with `name`, `fullName`, `yearFrom` and `yearTo` properties.
  - Added `circuitName` and `circuitFullName` properties to the `Race` object.
  - Changed the `previousNames` property of the `Circuit` object from an array of strings to an array of `CircuitPreviousName` objects.
- Sprint Fastest Laps ([#181](https://github.com/f1db/f1db/discussions/181))
  - Added `sprintFastestLaps` property to the `Race` object.
  - Added `bestSprintStartingGridPosition`, `totalSprintRaceLaps` and `totalSprintFastestLaps` properties to the `Driver`, `SeasonDriver`, `Constructor`, `SeasonConstructor`, `EngineManufacturer`, `SeasonEngineManufacturer`, `TyreManufacturer` and `SeasonTyreManufacturer` objects.
  - Added `sprint_fastest_lap` view to the SQL and SQLite database artifacts.
- Leading Laps ([#182](https://github.com/f1db/f1db/discussions/182))
  - Added `LeadingLap` object.
  - Added `leadingLaps` and `sprintLeadingLaps` properties to the `Race` object.
  - Added `lapsLed` property to the `RaceResult` object.
  - Added `totalRaceLapsLed` and `totalSprintRaceLapsLed` properties to the `Driver`, `SeasonDriver`, `Constructor`, `SeasonConstructor`, `EngineManufacturer`, `SeasonEngineManufacturer`, `TyreManufacturer` and `SeasonTyreManufacturer` objects.
  - Added `leading_lap` and `sprint_leading_lap` views to the SQL and SQLite database artifacts.
- Added `constructorPoints` property to the `RaceResult` object.

To accommodate these changes the JSON Schema has been updated to version `v7.0.0`.


## F1DB JSON Schema

The main [`f1db.schema.json`](https://raw.githubusercontent.com/f1db/f1db/main/src/schema/current/single/f1db.schema.json)
schema file contains all F1DB object definitions and serves as the main documentation.

For the splitted distributions the [splitted](https://github.com/f1db/f1db/tree/main/src/schema/current/splitted)
schema files must be used.

See the [Changelog](./CHANGELOG.md) for details about schema changes and version compatibility.


## F1DB SQL / SQLite Database

The SQLite database artifact contains all data in a relational database format
and can be used to directly query the data instead of processing the JSON format.

Starting from `v2024.3.0` SQL artifacts are available for MySQL, PostgreSQL and SQLite
that provide .sql dump files to import the schema and data directly in these database systems.

If you want to populate another database system (e.g. H2) then most likely the
PostgreSQL .sql dump file is your best option.\
If that doesn't work, and you want a .sql dump file for another database system to be added
to the release artifacts, then please create a [feature request](https://github.com/f1db/f1db/issues).


## Versioning

Releases are versioned using a "customized" [CalVer] versioning scheme:

    YYYY.RR.MICRO(-MODIFIER)

which uses the following conventions:

- **YYYY** – Full year of the season – `2027`, ..
- **RR** – Round number within the season – `0`, `1`, `2`, .., `10`, `11`, ..
- **MICRO** – Patch version – `0`, `1`, `2`, ..
- **MODIFIER** – An optional text tag like `dev`, `alpha`, `beta`, `rc`, ..

Note this is basically the `YYYY.MINOR.MICRO(-MODIFIER)` pattern where `MINOR` indicates the round number (`RR`).

Examples:

- **2027.0.0** – Pre-season release before the 1<sup>st</sup> race round of the 2026 season.
- **2027.0.1** – First pre-season patch release before the 1<sup>st</sup> race round of the 2026 season.
- **2027.1.0** – Final release after the 1<sup>st</sup> race round of the 2026 season.
- **2027.2.0** – Final release after the 2<sup>nd</sup> race round of the 2026 season.
- **2027.2.1** – First patch release after the 2<sup>nd</sup> race round of the 2026 season.
- **2027.2.2** – Second patch release after the 2<sup>nd</sup> race round of the 2026 season.

As you can see we use a special **RR** `0` for pre-season releases.


## Circuit SVG Assets

Matching SVG assets for all circuit layouts are available in [`src/assets/circuits`](https://github.com/f1db/f1db/tree/main/src/assets/circuits).

Because these SVG files rarely change, they are not bundled with the standard release artifacts.\
Instead, they can be downloaded directly from the repository.

Each circuit layout is provided in four styles: black, black-outline, white, and white-outline.

<br>

<div>
  <img src="https://raw.githubusercontent.com/f1db/f1db/refs/heads/main/src/assets/circuits/black/silverstone-8.svg#gh-light-mode-only"
       alt="black"
       width="200" />
  <img src="https://raw.githubusercontent.com/f1db/f1db/refs/heads/main/src/assets/circuits/black-outline/silverstone-8.svg#gh-light-mode-only"
       alt="black-outline"
       width="200" />
  <img src="https://raw.githubusercontent.com/f1db/f1db/refs/heads/main/src/assets/circuits/white/silverstone-8.svg#gh-dark-mode-only"
       alt="white"
       width="200" />
  <img src="https://raw.githubusercontent.com/f1db/f1db/refs/heads/main/src/assets/circuits/white-outline/silverstone-8.svg#gh-dark-mode-only"
       alt="white-outline"
       width="200" />
</div>


## Community

The F1DB community can be found on [GitHub Discussions](https://github.com/f1db/f1db/discussions), where you can ask and answer questions, voice ideas, and share your projects.

Keep in touch with us by following us on [X (Twitter)](https://twitter.com/f1db_com) or [Bluesky](https://bsky.app/profile/f1db.com).


## Reporting Data Issues

We use [GitHub Issues](https://github.com/f1db/f1db/issues) to track data issues or related problems.

If you found a data issue which is not reported yet, please [create a new issue](https://github.com/f1db/f1db/issues/new).

## Building from Source

To build the distribution zips simply run:

    ./gradlew clean build

or without running the tests (way faster):

    ./gradlew clean build -x test

The build requires Java 25, running the tests requires an environment with Docker.


## Releasing

[GitHub Actions](https://github.com/f1db/f1db/actions) is used to build and upload new releases by creating a new git tag.

Follow these steps:

1. Update the version number in `gradle.properties`
2. `git commit -am "release: v<version>"`
3. `git push`
4. `git tag -a v<version> -m "release: v<version>"`
3. `git push origin v<version>`

and the release action is automatically triggered by pushing the new tag.


## Authors and Contributors

- [Marcel Overdijk](https://github.com/marceloverdijk) – Creator and core maintainer of F1DB
- [Jules Roy](https://github.com/julesr0y) – [Circuit SVG assets](https://github.com/f1db/f1db/tree/main/src/assets/circuits)

For a full list of all contributors, see [GitHub Contributors](https://github.com/f1db/f1db/graphs/contributors).


## Projects using F1DB

- 🌐 [Apex Attribution](https://bolt-chaos.github.io/apex-attribution/) – Causal model separating driver skill from car performance, with an interactive "put any driver in any car" explorer
- 🌐 [BonoMyWordsAreGone](https://bonomywordsaregone.com/) – Daily Formula 1 guessing Wordle-style games
- 🌐 [F1+](https://formula1.plus/) – F1 Predictions, Live Standings & Race Intelligence
- 🍎 [F1nally](https://apps.apple.com/us/app/f1nally/id1618275556) – iOS app to quickly view the F1 schedule and results
- 📅 [F1-Kalender](https://f1-kalender.nl/) – Dutch website with F1 schedule, iCal feed, weather predictions and results
- 🌐 [F1·versus](https://f1-versus.com/) – F1 GOAT calculator: build your own formula, see the all-time ranking, share the debate
- 🌐 [F1 GOAT](https://hound83.github.io/f1-goat/) – Compare Formula 1 drivers across eras using race pace, qualifying and teammate comparisons
- ⚙️ [F1 GraphQL API](https://f1-graphql.davideladisa.it/) – Historical and real-time Formula 1 data accessible via GraphQL
- 🌐 [F1 Points Tracker](https://kprinsloo-sports.github.io/f1-points-tracker/) - Driver and constructor points after every Grand Prix
- 🌐 [F1 Speed](https://f1speed.one/) - F1® fan site, focused on presenting as much data from the beginning to today as possible
- 🌐️ [fastestlap.io](https://fastestlap.io/) – Go-to source for Formula 1 history and statistics
- 🌐 [FlatSpot.Club](https://flatspot.club/) – Comprehensive Formula 1 history website featuring biographies, events, teams, timelines and historical statistics
- 🌐 [formula-rossa](https://formula-rossa.it/) - Italian F1® fan site that presents statistics, rankings, and a historical archive
- 🌐 [GRIDBRIEF](https://gridbrief.net/) - Know the Weekend
- 📱 [GridUP](https://play.google.com/store/apps/details?id=com.gridup.app) - Android app that displays scenarios for how each driver can win the F1 Championship
- 🌐️ [Gridvex](https://gridvex.app/) – Modern F1 stats & data web app covering standings, schedules, race reports, head-to-head and more
- ⚙️ [Gridvex API](https://api.gridvex.app/docs/api) - Free F1 REST API with comprehensive endpoints
- 🌐 [nitropex](https://nitropex.es/) – Spanish-language F1 statistics: every race since 1950, driver and team profiles, circuits and all-time records
- 🤖 [OvertakeGP](https://play.google.com/store/apps/details?id=com.kkgosu.overtakegp) – OvertakeGP is a fast, focused Formula 1® companion that brings decades of racing data into one clean app
- 🌐 [Pole Position Fantasy League](https://polepositionfantasyleague.com/) – Free F1 fantasy for you and your mates
- 🌐 [RaceDataHub](http://www.racedatahub.com/) – Formula 1 results, standings and statistics
- ⚙️ [RacingHub API](https://racinghub.net/api/v1/docs) – Free & open-source F1 REST API with Python/JS clients and MCP support
- 🌐 [Scorewit F1](https://www.scorewit.com/f1) – Free daily Formula 1 history trivia with computed driver, constructor, season and circuit reference pages
- 💻 [Vettel](https://github.com/cebem1nt/vettel) - A CLI tool to get season/race/sprint results, circuit records, season calendar, and other info about Formula 1 

Are you using F1DB? We'd love to feature your project!\
Please send us a message, create an [issue](https://github.com/f1db/f1db/issues/new), or open a pull request to add it here.


## License

[![Creative Commons License][CC BY Icon Normal]][CC BY]

F1DB is licensed under a [Creative Commons Attribution 4.0 International License][CC BY].


[F1DB]: https://www.f1db.com
[CalVer]: https://calver.org/
[CC BY]: http://creativecommons.org/licenses/by/4.0/
[CC BY Icon Compact]: https://i.creativecommons.org/l/by/4.0/80x15.png
[CC BY Icon Normal]: https://i.creativecommons.org/l/by/4.0/88x31.png
[CC BY Plaintext]: https://creativecommons.org/licenses/by-sa/4.0/legalcode.txt
