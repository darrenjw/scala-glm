# Release procedure

## Snapshot release

* `sbt +test`
* `sbt +package`
* `sbt +publishSigned`
* Check it seems OK: https://central.sonatype.com/repository/maven-snapshots/com/github/darrenjw/


## Proper release

* Check ReleaseNotes OK
* Remove snapshot from version in `build.sbt`
* `sbt test package`
* Check everything OK
* `sbt +publishSigned` (stages a bundle locally)
* `sbt sonaRelease` (uploads bundle to the Central Portal and releases; `sonaUpload` to upload only and release manually)
* Check it seems OK: https://central.sonatype.com/publishing/deployments and https://repo1.maven.org/maven2/com/github/darrenjw/
* Check/edit ReadMe version numbers
* Bump version numbers for examples and example scripts and re-run to check
* Commit and push
* Check GitHub OK
* Do a GitHub release
* Bump version to next snapshot in `build.sbt`



#### eof


