
up:
	docker compose -f compose.yaml -p task-board up -d

down:
	docker compose -f compose.yaml -p task-board down \
	&& docker compose rm -fsv \
	&& docker volume rm task-board_postgres_data

reset: down up

test:
	./gradlew test

test-unit:
	./gradlew test --tests "taskboard.task_board.auth.RegisterTest" --tests "taskboard.task_board.auth.LoginTest"


