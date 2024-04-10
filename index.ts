import {Project, SyntaxKind} from "ts-morph";

const project = new Project({});

project.addSourceFilesAtPaths("src/**/*")
const sourceFiles = project.getSourceFiles()
// console.debug(sourceFiles)
sourceFiles.forEach(file => {
    const statement = file.getStatementByKind(SyntaxKind.ExpressionStatement)
    if (statement) {
        console.log(statement)
        console.log(statement.getText())
        const binExp = statement.getChildAtIndexIfKindOrThrow(0, SyntaxKind.BinaryExpression)
        const propAccessExp = binExp.getChildAtIndexIfKindOrThrow(0, SyntaxKind.PropertyAccessExpression)
        const imageId = propAccessExp.getChildAtIndexIfKindOrThrow(0, SyntaxKind.Identifier)
        console.log(imageId.getType().getText())
    }
})
