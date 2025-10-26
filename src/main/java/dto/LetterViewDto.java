package dto;

public record LetterViewDto
        (Integer id,
         String title,
         String year,
         String text,
         String sender,
         Integer senderId,
         String respondent,
         Integer respondentId,
         String user,
         String userUuid) {}
