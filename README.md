# Nullify

**Can tactical organization erase a talent gap?**

Nullify is a football match simulator and tactical analysis engine written in Java. It models players, roles and tactics, simulates matcher as probabilistic event sequences, and runs them thousands of times to answer questions that opinion alone cannot:

- How much can a well-organized underdog increase its chance of beating a powerhouse?
- Which tactic best nullifies a specific opponent, based on each player's attributes?
- Which players do not fit the coach's game model, and where would they fit instead?
- Which signing would raise the team's win probability the most?

The long-term goal is to democratize tactical analysis: bring probabilistic decision support, today restricted to rich clubs with data departments, to small clubs, youth teams and university athletics.

## Status

Early development. The MVP is under construction:

- [ ] Core domain model (Player, Role, Team, Tactic)
- [ ] Match simulation engine (event-based, pitch zones)
- [ ] Monte Carlo aggregation (win / draw / loss probabilities)
- [ ] Engine calibration against real match statistics
- [ ] First experiment: organized underdog vs. powerhouse
- [ ] Real data ingestion (StatsBomb open data)
- [ ] Tactical optimizer
- [ ] Squad analysis modules (fit, repositioning, signing priority, replaceability)
- [ ] Match visualization

## Architecture

Plain Java Core, no framework. Spring Boot enters later, only as an API layer.

| Module     | Responsibility |
|------------|--------------------------------------------------|
|`Core`      | Domain model and match simulation engine |
|`data`     | Ingestion of external data into the domain model |
|`analysis` | Tactical optimizer and squad analysis questions|
|`app`      | Entry point: runs experiments and prints results|

## How it works

1. Each player has a small set of attribute (pace, passing, finishing, marking, positioning, stamina).
2. Each tactical role demands an attribute profile; the distance between a player and a role is their **fit**.
3. The same match is simulated thousand of times (Monte Carlo), producing win probabilities and score distributions instead of single, anecdotal results.
4. The engine is calibrated so simulated football resembles real football: goals per match, draw rate score distribution are checked against real statistics.

## Tech stack

- Java 25
- Maven
- JUnit 5

## Author

Daniel de Lima - ADS student at UNICAMP, backend developer focused on Java and Spring Boot.

GitHub: [@devdelima](https://github.com/devdelima)