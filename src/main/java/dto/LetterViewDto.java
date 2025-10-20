package dto;

public record LetterViewDto
        (Integer id,
         String title,
         String year,
         String text,
         String sender,
         String respondent,
         String user) {}
