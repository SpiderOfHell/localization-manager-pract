from localization_pipeline import (
    calculate_project_progress,
    search_translation_memory,
    validate_localization_package,
)


def test_search_translation_memory():
    translations = [
        {"id": 1, "term_id": 1, "lang": "ru", "value": "Новая игра", "status": "APPROVED"},
        {"id": 2, "term_id": 2, "lang": "ru", "value": "Настройки", "status": "NEW"},
    ]
    res = search_translation_memory(translations, "ИГРА")
    assert len(res) == 1
    assert res[0]["id"] == 1


def test_calculate_project_progress():
    terms = [{"id": 1, "key": "a"}, {"id": 2, "key": "b"}]
    translations = [
        {"term_id": 1, "lang": "ru", "status": "APPROVED"},
        {"term_id": 2, "lang": "ru", "status": "TRANSLATED"},
    ]
    assert calculate_project_progress(terms, translations, "ru") == 50.0


def test_validate_localization_package_with_errors():
    terms = [{"id": 1, "key": "k1"}, {"id": 2, "key": "k2"}]
    translations = [{"term_id": 1, "lang": "ru", "value": "Тест", "status": "APPROVED"}]
    issues = [{"id": 5, "description": "Обрезан шрифт", "resolved": False}]

    report = validate_localization_package(terms, translations, issues)
    assert report["is_ready_for_release"] is False
    assert report["errors_count"] == 2
