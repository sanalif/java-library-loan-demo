# Java library loan demo

Java package and encapsulation exercise for listing library books and toggling their borrowed state through a user.

## Origin and attribution

Local documentation draft for `sanalif/105223004_THT5_PBO`. The original repository name and existing source authorship are retained. This repository is preserved as an educational Java/PBO assignment, not presented as a production system. The identifier in the original repository name is retained for traceability; no new authorship claim is made.

## Features

- Book collection rendered as a table
- Book borrowing and return state
- User delegates borrow and return operations
- Static book counter example

## Technology and requirements

- JDK with javac and java; exact version not declared
- Java Standard Library only; no third-party imports found

## Installation and run status

No installation or run procedure has been verified for this snapshot. Executable setup commands are intentionally withheld from this draft. Review the requirements and known limitations first; an isolated build or preview is needed before publishing a tested procedure.

## Known limitations and compile obstacles

The counter named available books only increments on construction and does not track borrowing. Borrower ownership is not recorded, and public setters can bypass state transitions.

## Source guide

- `Main.java`
- `librarysystem/Buku.java`
- `librarysystem/Perpustakaan.java`
- `librarysystem/User.java`

## Inspection evidence

- `Main.java:4`
- `librarysystem/Buku.java:8`
- `librarysystem/Perpustakaan.java:18`
- `librarysystem/User.java:30`

## Scope and licensing

Only the downloaded default branch (`main`) was inspected, not repository history. No source or remote GitHub changes were made. No license file was found in the collected snapshot; this draft does not select a license or grant reuse rights. Runtime remains untested.
## Repository identity

Current repository: `sanalif/java-library-loan-demo`. Original repository identifier: `105223004_THT5_PBO`. The original coursework context and contribution history are retained.
